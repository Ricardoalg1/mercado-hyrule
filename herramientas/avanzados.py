"""Prácticas independientes de Java 21, Spring, sistemas y clientes web."""
import re
from textwrap import indent

def generar(filas):
    banco={f["id"]:f for f in filas}
    def leccion(id, reto, expresion, casos, clave, inicio='', patron='', extra='', mv=False):
        f=banco[id]
        pruebas=[]
        for caso in re.split(r';(?=[^;]*~)',casos):
            entrada,salida=caso.split('~')
            pruebas.append([entrada.split(),salida.replace("§",";")])
        imports='import java.util.*;\nimport java.util.stream.*;\n'
        if mv:
            imports+='import org.springframework.http.*;\nimport reactor.core.publisher.*;\n'
            f['maven']=True
        tipos=[]
        for i,v in enumerate("xyz"):
            if re.search(r'\b'+v+r'\b',inicio+' '+expresion) and all(len(k)>i and k[i].lstrip('-').isdigit() for k,_ in pruebas):
                tipos.append(f'int {v} = Integer.parseInt(a[{i}]);')
        def programa(cuerpo):
            lineas='\n'.join(tipos+([inicio] if inicio else [])+[cuerpo])
            return imports+'\npublic class Main {\n'+(indent(extra,'    ')+'\n' if extra else '')+'    public static void main(String[] a) throws Exception {\n'+indent(lineas,'        ')+'\n    }\n}\n'
        final=expresion[1:] if expresion.startswith('!') else 'System.out.println('+expresion+');'
        f["ampliacion"]=f.get("reto","")
        f.update(inicial=programa('// TODO '+reto+'\nthrow new UnsupportedOperationException("Pendiente");'),solucion=programa(final),pruebas=pruebas,objetivo=reto,reto=reto,explicacion=clave)
        if patron:f["patron"]=patron
        guia,esperado=pruebas[-1]
        f["ejemplo"]=f"Ensayo de mesa · {' '.join(guia) or 'sin argumentos'} → {esperado}. {clave}"
        f["pistas"]=[f.get("porque") or f['teoria'],clave,'Secuencia de control: lee '+str(len(guia))+' valores en a → '+reto+' → muestra una línea con System.out.println.']

    def j(i,*args,**kw):leccion(f'J{i:02}',*args,**kw)
    def s(i,*args,**kw):j(i,*args,mv=True,**kw)
    j(1,'Guarda los nombres del carrito en un record, vacía el carrito original e imprime la lista del recibo.',
      """!var recibo = new Venta(List.copyOf(carrito));
carrito.clear();
System.out.println(recibo.lineas());""",'leche escudo~[leche, escudo];pez~[pez];~[];sal sal~[sal, sal]','Si ambas variables apuntan al mismo ArrayList, clear modifica también el recibo. Haz una copia defensiva antes de vaciar. Los String son inmutables.',
      'record Venta(List<String> lineas) {}\nvar carrito = new ArrayList<>(Arrays.asList(a));',r'\.clear\s*\(')
    j(2,'Devuelve las unidades de la venta o cero si la operación se canceló. Usa switch exhaustivo sin default.',
      'switch (r) { case Venta(int n) -> n; case Cancelada c -> 0; }',
      '3 si~3;8 no~0;2 si~2;1 no~0','El compilador enumera las implementaciones permitidas y comprueba que cada resultado tenga una rama.',
      'Resultado r = a[1].equals("si") ? new Venta(x) : new Cancelada();','switch',
      'sealed interface Resultado permits Venta, Cancelada {}\nrecord Venta(int unidades) implements Resultado {}\nrecord Cancelada() implements Resultado {}')
    j(3,'Copia las bebidas desde una lista de Bebida a un destino de objetos sin borrar el alimento. Imprime el tamaño total.',
      '!copiar(origen, destino);\nSystem.out.println(destino.size());','agua leche~3;agua~2;~1;agua te jugo~4','La fuente produce elementos de T y el destino admite T o cualquier supertipo. El índice cero pertenece al alimento.',
      'var origen = Arrays.stream(a).map(Bebida::new).toList();\nList<Object> destino = new ArrayList<>();\ndestino.add("Manzana");','copiar\\s*\\(origen',
      'record Bebida(String nombre) {}\nstatic <T> void copiar(List<? extends T> src, List<? super T> dst) { dst.addAll(src); }')
    j(4,'Suma cantidades por aldea. Cada argumento tiene forma aldea:cantidad. Imprime el mapa por orden alfabético.',
      """!for (String envio : a) {
    String[] par = envio.split(":");
    lista.merge(par[0], Integer.parseInt(par[1]), Integer::sum);
}
System.out.println(lista);""",'K:3 K:5~{K=8};B:0 A:2~{A=2, B=0};~{};K:5 K:3~{K=8}','Una misma aldea puede llegar dos veces. Combina el valor anterior y el nuevo en lugar de reemplazarlo. TreeMap ordena las claves.',
      'var lista = new TreeMap<String,Integer>();')
    j(5,'Lanza x solicitudes en hilos virtuales que compiten por un escudo. Imprime el número de confirmaciones al terminar todos.',
      """!try (var grupo = java.util.concurrent.Executors.newVirtualThreadPerTaskExecutor()) {
    for (int i = 0; i < x; i++) grupo.submit(() -> {
        if (disponible.compareAndSet(true, false)) ventas.incrementAndGet();
    });
}
System.out.println(ventas.get());""",'100~1;0~0;8~1;1~1','Una transición atómica de disponible a vendido permite un ganador. Cerrar el ejecutor espera a cada viajero.',
      'var disponible = new java.util.concurrent.atomic.AtomicBoolean(true);\nvar ventas = new java.util.concurrent.atomic.AtomicInteger();','[Vv]irtual')
    j(6,'Cada argumento es la clave de una reserva de un frasco. Devuelve stock restante con diez iniciales y hasta diez claves distintas.',
      '10 - new HashSet<>(List.of(a)).size()','A A B~8;R R R~9;~10;A B C D~6','Una clave única identifica una única venta. El conjunto recuerda claves durante la ejecución, pero se pierde al reiniciar.')
    s(7,'Averigua si el classpath contiene el componente web indicado por su nombre de clase completo. Imprime true o false.',
      'org.springframework.util.ClassUtils.isPresent(a[0], Main.class.getClassLoader())',
      'org.apache.catalina.startup.Tomcat~true;no.existe.Portal~false;org.springframework.web.servlet.DispatcherServlet~true;java.lang.String~true','Un starter incorpora dependencias transitivas. El cargador busca la clase en todos los archivos disponibles sin arrancar Tomcat.',patron='ClassUtils|Class.forName|loadClass')
    j(8,'Dada una clase Java con paquete, genera su ruta en un JAR ejecutable de Spring Boot.',
      '"BOOT-INF/classes/" + a[0].replace(\'.\', \'/\') + ".class"','dev.hyrule.App~BOOT-INF/classes/dev/hyrule/App.class;Main~BOOT-INF/classes/Main.class;a.b.C~BOOT-INF/classes/a/b/C.class;z.X~BOOT-INF/classes/z/X.class','Dentro de BOOT-INF/classes cada punto separa un directorio. La extensión del bytecode es .class.')
    s(9,'Registra un proveedor predeterminado con nombre Hyrule solo cuando no exista uno personalizado. Imprime el proveedor efectivo.',
      """!if (beans.getBeanNamesForType(String.class).length == 0)
    beans.registerSingleton("base", "Hyrule");
System.out.println(beans.getBean(String.class));""",'auto~Hyrule;Zora~Zora;Tarrey~Tarrey;Orni~Orni','Consulta el registro por tipo antes de proporcionar el valor de respaldo. Es la política que modela ConditionalOnMissingBean.',
      'var beans = new org.springframework.beans.factory.support.DefaultListableBeanFactory();\nif (!a[0].equals("auto")) beans.registerSingleton("local", a[0]);')
    j(10,'Determina si el paquete del segundo argumento coincide con el paquete raíz o es un subpaquete suyo.',
      'a[1].equals(a[0]) || a[1].startsWith(a[0] + ".")','dev.app dev.app.api~true;dev.app dev.apple~false;a a~true;org dev.app~false','El escaneo de componentes sigue la jerarquía de paquetes. El punto impide tratar prefijos parciales como ancestros.')
    j(11,'Cuenta cuántas tareas de empaquetado aparecen en una bitácora combinada de Maven y Gradle. Cuenta package y bootJar.',
      'Arrays.stream(a).filter(Set.of("package", "bootJar")::contains).count()','test package bootJar~2;help clean~0;bootJar~1;compile test package~1','Filtra el nombre de la tarea completa. Compilar prepara las clases y las tareas indicadas construyen el archivo.')
    j(12,'Simula el tipo anulable del recibo. Convierte el marcador - en ausencia y muestra pendiente o el nombre presente.',
      'Optional.ofNullable(nombre).orElse("pendiente")','-~pendiente;Zelda~Zelda;Link~Link;Impa~Impa','Un recibo previo al cobro puede carecer de comprador. Optional distingue la ausencia de un nombre existente.',
      'String nombre = a[0].equals("-") ? null : a[0];','Optional')
    j(13,'Compara la versión del JDK y el release del proyecto. Imprime si el JDK es al menos tan reciente como el release.',
      'Runtime.Version.parse(a[0]).feature() >= Integer.parseInt(a[1])','21.0.10 21~true;17.0.1 21~false;25 21~true;21 22~false','Compara el primer componente numérico. Este filtro inicial detecta un JDK antiguo, aunque también hay que comprobar los releases admitidos por javac.')
    s(14,'Lee catalogo.nombre de los argumentos --clave=valor de Spring o usa Kakariko si falta.',
      'origen.containsProperty("catalogo.nombre") ? origen.getProperty("catalogo.nombre") : "Kakariko"',
      '--catalogo.nombre=Tarrey~Tarrey;~Kakariko;--debug=true~Kakariko;--catalogo.nombre=Orni~Orni','Spring separa opciones por nombre. Consultar una clave precisa evita depender de la posición de cada opción.',
      'var origen = new org.springframework.core.env.SimpleCommandLinePropertySource(a);')
    s(15,'Valida el precio x antes de aceptar una ficha. Imprime el estado HTTP 201 para precios de 1 a 1000000 y 400 fuera de rango.',
      '(x >= 1 && x <= 1000000 ? HttpStatus.CREATED : HttpStatus.BAD_REQUEST).value()','0~400;1~201;1000001~400;1000000~201','Los dos límites son inclusivos. Una ficha rechazada debe quedar fuera del repositorio.')
    j(16,'Cotiza dos veces y muestra el segundo total y el stock original separados por /. Argumentos: stock, precio, unidades.',
      '!p.cotizar(z);\nSystem.out.println(p.cotizar(z) + "/" + p.stock());','2 30 2~60/2;3 9 1~9/3;7 2 5~10/7;1 3 1~3/1','El cálculo de lectura solo combina precio y cantidad. La cantidad física cambia al reservar.',
      'record Producto(int stock,int precio){ int cotizar(int n){ return n*precio; } }\nvar p = new Producto(x,y);')
    j(17,'Crea la ficha 73 con el primer precio y reemplázala con los siguientes. Imprime tamaño/precio final.',
      '!for (String precio : a) fichas.put(73, precio);\nSystem.out.println(fichas.size()+"/"+fichas.get(73));','30 32 32~1/32;2~1/2;10 5~1/5;2 2~1/2','Escribir bajo la misma clave reemplaza el estado anterior. Repetir PUT conserva el tamaño.',
      'var fichas = new HashMap<Integer,String>();')
    s(18,'Retira en orden los identificadores indicados del catálogo 73,74. Imprime los códigos HTTP de cada DELETE separados por comas.',
      'Arrays.stream(a).map(id -> ids.remove(id) ? HttpStatus.NO_CONTENT : HttpStatus.NOT_FOUND).map(e -> String.valueOf(e.value())).collect(Collectors.joining(","))',
      '73 73~204,404;74 73~204,204;10~404;74 74 73~204,404,204','remove informa si existía la clave. Repetir el borrado deja el mismo estado aunque cambie la respuesta.',
      'var ids = new HashSet<>(List.of("73","74"));')

    sql='var db = java.sql.DriverManager.getConnection("jdbc:h2:mem:aldea");\nvar q = db.createStatement();\nq.execute("CREATE TABLE puesto(id INT PRIMARY KEY, stock INT)");\nq.executeUpdate("INSERT INTO puesto VALUES(73,"+x+")");'
    stock='var filas = q.executeQuery("SELECT stock FROM puesto WHERE id=73");\nfilas.next();\nSystem.out.println(filas.getInt(1));'
    s(19,'Abre una segunda conexión a la misma base H2 en memoria mientras sigue viva la primera e imprime el stock de 73.', '!try(var otra = java.sql.DriverManager.getConnection("jdbc:h2:mem:aldea")) {\n    '+stock.replace("q.executeQuery","otra.createStatement().executeQuery").replace("\n","\n    ")+'\n}', '4~4;0~0;12~12;2~2','La URL incluye el nombre de la base en memoria. Una base con otro nombre no tendría esa tabla. Al cerrar la última conexión desaparece por defecto.',sql,'otra|Connection.*Connection')
    s(20,'Cambia stock x a y dentro de una transacción JDBC. Deshazla y lee el stock de la base.', '!db.setAutoCommit(false);\nq.executeUpdate("UPDATE puesto SET stock="+y);\ndb.rollback();\n'+stock,'8 3~8;0 5~0;1 0~1;4 6~4','Ejecutar SQL no implica confirmar una transacción. Desactiva el commit automático antes de actualizar y revierte antes de consultar.',sql,r'\.rollback\(')
    s(21,'Intenta dos descuentos de y sobre stock x mediante UPDATE condicional. Imprime el número de descuentos aceptados.',
      '!int ventas=0;\nfor(int i=0;i<2;i++) ventas+=q.executeUpdate("UPDATE puesto SET stock=stock-"+y+" WHERE stock>="+y);\nSystem.out.println(ventas);','1 1~1;0 1~0;4 2~2;5 3~1','Incluye la condición en la escritura para evitar la separación entre comprobar y descontar. Cada ejecución devuelve el número de filas afectadas.',sql,'(?i)UPDATE.*WHERE')
    j(22,'Calcula cuántas consultas ahorras al reemplazar una consulta inicial y una por ficha por una única proyección. Recibes el tamaño del lote.', '1 + x - 1','20~20;0~0;1~1;90~90','Al crecer la lista, crecen las lecturas individuales. La proyección trae cada aldea junto a su artículo en el mismo viaje.')
    j(23,'Calcula atendidas con capacidad por puesto x, y puestos y demanda z. Hay 50 % de aciertos y hasta 120 lecturas por segundo.',
      '!int carga = Math.min(x*y,z);\nint aciertos = carga/2;\nSystem.out.println(aciertos+Math.min(120,carga-aciertos));','60 3 240~180;0 2 8~0;100 5 500~370;60 3 23~23','Aplica primero el límite conjunto. La mitad entera entra por caché y el almacén atiende los fallos hasta su límite.')
    s(24,'Convierte la duración de configuración de un cliente a milisegundos con DurationStyle.',
      'org.springframework.boot.convert.DurationStyle.detectAndParse(a[0]).toMillis()','2s~2000;1m~60000;45ms~45;0s~0','La unidad cambia el factor de conversión. Spring acepta duraciones simples y formatos ISO. Usa un tipo de duración en vez de cortar el último carácter.',patron="DurationStyle")
    s(25,'Devuelve el primer nombre de clase que no encuentre Spring. Escribe listo si están todas.',
      'Arrays.stream(a).filter(nombre -> !org.springframework.util.ClassUtils.isPresent(nombre, Main.class.getClassLoader())).findFirst().orElse("listo")','java.lang.Long foo.Bar~foo.Bar;java.lang.Object~listo;uno.A dos.B~uno.A;~listo','El informe de condiciones examina dependencias opcionales. La búsqueda corta al encontrar la primera ausente.')
    j(26,'Para el paquete dev.hyrule y sus hijos habilita DEBUG durante los primeros 300 segundos. En cualquier otro caso usa INFO. Recibes segundos y paquete.',
      'x < 300 && (a[1].equals("dev.hyrule") || a[1].startsWith("dev.hyrule.")) ? "DEBUG" : "INFO"','0 dev.hyrule~DEBUG;300 dev.hyrule~INFO;299 dev.hyrule.api~DEBUG;8 org.datos~INFO','Aplica simultáneamente el intervalo temporal y el filtro de paquete. Evita registrar claves y cuerpos de autenticación.')
    j(27,'Cuenta peticiones de un mismo puesto durante el minuto de la primera. Cada argumento expresa segundos desde la apertura.',
      'Arrays.stream(a).parallel().mapToInt(Integer::parseInt).filter(t -> t/60 == x/60).count()','58 59 60~2;60 119 120~2;0~1;10 10 11~3','El cociente entero separa las ventanas de un minuto. En Redis se incorporaría a la clave y cada llegada ejecutaría INCR.')
    s(28,'Crea un índice único de stock en el laboratorio H2. Inserta otra fila con stock y. Responde duplicado si SQLState es 23505 o creado.',
      '!q.execute("CREATE UNIQUE INDEX valor ON puesto(stock)");\ntry {\n    q.executeUpdate("INSERT INTO puesto VALUES(74,"+y+")");\n    System.out.println("creado");\n} catch(java.sql.SQLException e) {\n    if(!"23505".equals(e.getSQLState())) throw e;\n    System.out.println("duplicado");\n}', '5 5~duplicado;4 8~creado;0 0~duplicado;7 5~creado','El motor impone la restricción aunque dos clientes escriban. El código de error de H2 se debe contrastar con el motor final antes de migrar.',sql,'(?i)UNIQUE')
    j(29,'Construye una instantánea de unidades x y tarifa y. El catálogo cambia después a z. Muestra el importe persistido.',
      '!var recibo = new Linea(x,y);\ny = z;\nSystem.out.println(recibo.unidades()*recibo.precio());','2 16 20~32;3 10 1~30;0 20 99~0;5 4 8~20','El documento guarda los valores de la compra. Consultar el catálogo al leer un recibo antiguo lo revaloraría.', 'record Linea(int unidades, int precio) {}','new Linea')
    j(30,'Desde el nodo indicado cuenta las otras aldeas distintas alcanzables en uno o dos tramos dirigidos.',
      '!var vistas = new HashSet<>(mapa.get(a[0]));\nfor(String vecina : mapa.get(a[0])) vistas.addAll(mapa.get(vecina));\nvistas.remove(a[0]);\nSystem.out.println(vistas.size());','A~3;B~2;C~3;D~0','Expande solo la primera frontera. Un conjunto descarta repeticiones y eliminar el origen evita contarlo en un ciclo.',
      'var mapa = Map.of("A", List.of("B","C"), "B", List.of("A"), "C", List.of("B","D"), "D", List.<String>of());')
    s(31,'Escapa el nombre del puesto para insertarlo como texto HTML. Si falta, imprime vacío.', 'a.length == 0 ? "vacío" : org.springframework.web.util.HtmlUtils.htmlEscape(a[0])','<b>~&lt§b&gt§;A&B~A&amp§B;~vacío;Link~Link','Para texto HTML, los signos con significado especial se convierten en entidades. El contexto de un script o una URL requiere otras reglas.')
    s(32,'Construye la respuesta 303 para la ficha creada e imprime estado y Location separados por un espacio.',
      '!var r = ResponseEntity.status(HttpStatus.SEE_OTHER).location(java.net.URI.create("/productos/"+x)).build();\nSystem.out.println(r.getStatusCode().value()+" "+r.getHeaders().getLocation());','73~303 /productos/73;5~303 /productos/5;101~303 /productos/101;2~303 /productos/2','La ubicación identifica la ficha. El navegador sigue la redirección con GET y refrescar esa vista evita repetir el alta.',patron='ResponseEntity')
    j(33,'Construye un aviso público con el artículo y el stock en formato artículo=stock. El tercer argumento, la cuenta, es privado.',
      'a[0]+"="+a[1]','arco 2 Link~arco=2;leche 0 Impa~leche=0;sal 10 Zelda~sal=10;arco 4 Zora~arco=4','Una lista explícita de campos públicos impide que los datos nuevos del comando privado terminen publicados.')
    j(34,'Recibes versión actual y versiones de mensajes. Ignora duplicados y atrasados. Ante un salto devuelve recargar. Si no hay huecos devuelve la versión final.',
      '!for(int i=1;i<a.length;i++) {\n    int v=Integer.parseInt(a[i]);\n    if(v>x+1){ System.out.println("recargar"); return; }\n    x=Math.max(x,v);\n}\nSystem.out.println(x);','10 11 11 12~12;10 13~recargar;7 5~7;3 4 5~5','Avanza solo con la siguiente versión. Si falta un mensaje anterior no puedes reconstruir el estado con seguridad.')
    s(35,'Transforma el flujo de demandas en una lista de atendidas con capacidad de 80 por turno. Usa Flux y conserva los ceros.',
      'Flux.fromArray(a).map(Integer::parseInt).map(n -> Math.min(80,n)).collectList().block()','90 0 40~[80, 0, 40];~[];1 2~[1, 2];82~[80]','map produce una señal por entrada. Al final de esta consola se espera un único resultado. No bloquees un bucle de eventos.',patron='Flux')
    s(36,'Cuenta cuántas llamadas JDBC deben salir del bucle de eventos. Cada argumento es una operación del flujo, en minúsculas.',
      'Flux.fromArray(a).filter("jdbc"::equals).count().block()','jdbc cache jdbc~2;cache~0;~0;jdbc~1','Envolver E/S bloqueante en un flujo no cambia el controlador. Aísla la operación o elige un controlador reactivo.',patron='Flux')
    s(37,'Modela una búsqueda asíncrona con Mono.justOrEmpty sobre el repositorio de memoria. Muestra el artículo o ausente.',
      'Mono.justOrEmpty(repo.get(x)).defaultIfEmpty("ausente").block()','73~escudo;12~ausente;1~leche;2~ausente','Una consulta de cero o una fila puede completar sin emitir datos. Sustituye la señal vacía antes de materializar el resultado.', 'var repo=Map.of(73,"escudo",1,"leche");','Mono')
    s(38,'Cancela la suscripción tras tres señales. Muestra la lista recibida aunque el flujo sea más corto.',
      'Flux.fromArray(a).take(3).collectList().block()','A B C D~[A, B, C];~[];X~[X];1 2 3~[1, 2, 3]','El consumidor acota la secuencia. Cuando alcanza el límite, take cancela la suscripción aguas arriba.',patron='take')
    s(39,'Calcula pendientes para demanda x y puestos y de 80. Usa JUnit para afirmar que atendidas y pendientes conservan toda la demanda.',
      '!int pendientes=x-atendidas;\norg.junit.jupiter.api.Assertions.assertEquals(x,atendidas+pendientes);\nSystem.out.println(pendientes);','60 0~60;240 3~0;241 3~1;0 0~0','Aísla una regla sin red ni contenedor. Una propiedad debe cumplirse tanto en el límite como en el caso habitual.','int atendidas=Math.min(x,80*y);','assertEquals')
    s(40,'Para un porcentaje x crea una ResponseEntity con estado 200 en [0,100] o 400 si está fuera. Imprime el estado.',
      '(x>=0 && x<=100 ? ResponseEntity.ok() : ResponseEntity.badRequest()).build().getStatusCode().value()','101~400;0~200;100~200;-1~400','El contrato admite los extremos. La prueba de la respuesta es independiente del almacenamiento.',patron='ResponseEntity')
    s(41,'Inserta un segundo puesto de ID y en H2 y muestra 409 si se duplicó la clave primaria o 201 al crearlo.',
      '!try {\n    q.executeUpdate("INSERT INTO puesto VALUES("+y+",0)");\n    System.out.println(201);\n} catch(java.sql.SQLException e){\n    if(!"23505".equals(e.getSQLState())) throw e;\n    System.out.println(409);\n}', '3 73~409;3 74~201;1 1~201;0 73~409','La clave se valida al ejecutar la sentencia. En JPA puede diferirse hasta flush. Propaga errores ajenos a la duplicidad.',sql,"executeUpdate")
    s(42,'Aplica primero la comprobación del pase (si/no) y luego valida el porcentaje y. Muestra 401, 400 o 200.',
      '(!"si".equals(a[0]) ? HttpStatus.UNAUTHORIZED : y<0 || y>100 ? HttpStatus.BAD_REQUEST : HttpStatus.OK).value()','no 101~401;si 101~400;si 100~200;no 30~401','La seguridad precede al controlador. Un pase ausente impide distinguir errores del cuerpo.')
    s(43,'Evalúa el patrón Spring /productos/** contra una ruta. Devuelve si la cadena de productos la atenderá.',
      'new org.springframework.util.AntPathMatcher().match("/productos/**",a[0])','/productos~true;/productos/73~true;/productosX~false;/pases~false','Una coincidencia de ruta decide qué cadena se aplica. La autorización se evalúa después.',patron='AntPathMatcher')
    j(44,'Modela el formulario. GET permite lectura. POST requiere un marcador CSRF distinto de - e igual al de la sesión. Recibes método, esperado, recibido. Imprime 200 o 403.',
      'a[0].equals("GET") || a[0].equals("POST") && !a[1].equals("-") && a[1].equals(a[2]) ? 200 : 403','GET - -~200;POST A A~200;POST A B~403;POST - -~403','Compara solo marcadores ficticios. En un servidor real delega la validación al filtro CSRF del framework.')
    j(45,'Clasifica metadatos ya validados. ID con destino cliente sirve para sesión. ACCESS con destino api sirve para consulta. En los demás casos responde rechazo.',
      'switch(a[0]+"/"+a[1]) {case "ID/cliente" -> "sesión"; case "ACCESS/api" -> "consulta"; default -> "rechazo";}','ID cliente~sesión;ID api~rechazo;ACCESS api~consulta;ACCESS cliente~rechazo','El destinatario y el tipo deben coincidir. Esta clasificación presupone que el proveedor ya verificó los tokens.')
    s(46,'Convierte ámbitos de un JWT de aula en autoridades de Spring y comprueba SCOPE_bazar. Imprime 200 o 403.',
      '!var conversor = new org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter();\nboolean valido=conversor.convert(pase).stream().anyMatch(p -> p.getAuthority().equals("SCOPE_bazar"));\nSystem.out.println(valido ? 200 : 403);','bazar~200;otro bazar~200;bazar2~403;otro~403','El conversor añade un prefijo al ámbito. Compara una autoridad entera y presupone que otra capa autenticó el pase.',
      'var pase=org.springframework.security.oauth2.jwt.Jwt.withTokenValue("demo").header("alg","RS256").claim("scope", String.join(" ",a)).build();','JwtGrantedAuthoritiesConverter')
    j(47,'Cuenta bibliotecas .jar dentro de BOOT-INF/lib/ en el listado de un ejecutable.',
      'Arrays.stream(a).filter(r -> r.startsWith("BOOT-INF/lib/") && r.endsWith(".jar")).count()','BOOT-INF/lib/a.jar app.jar~1;~0;BOOT-INF/lib/a.jar BOOT-INF/lib/b.jar~2;BOOT-INF/lib/a.txt~0','Las clases de negocio y las bibliotecas se empaquetan en rutas distintas. Filtra directorio y extensión.')
    j(48,'Comprueba que la referencia de imagen termine en @sha256: y 64 dígitos hexadecimales minúsculos. Esta validación solo revisa el formato.',
      'a[0].matches(".+@sha256:[a-f0-9]{64}")','app@sha256:'+'a'*64+'~true;app:1~false;app@sha256:abc~false;app@sha256:'+'0'*64+'~true','Una etiqueta puede cambiar de destino. Un identificador con algoritmo y longitud definidos permite fijar la referencia.')
    j(49,'Recibes tamaños en MB de capas inmutables y un último argumento de espacio visible. Calcula el espacio retenido que ya no se ve.',
      'Arrays.stream(a,0,a.length-1).mapToInt(Integer::parseInt).sum()-Integer.parseInt(a[a.length-1])','10 3 10~3;20 20~0;9 8 2 10~9;5 0~5','Las capas inferiores siguen ocupando espacio. Resta el tamaño útil al total transferido.')
    j(50,'Recibes liveness y readiness (1 o 0). Indica reiniciar si falla la primera, retirar si solo falla la segunda o servir.',
      'x==0 ? "reiniciar" : y==0 ? "retirar" : "servir"','1 1~servir;1 0~retirar;0 0~reiniciar;0 1~reiniciar','Una instancia viva puede tardar en estar lista. Quitar tráfico es más suave que reiniciar.')
    j(51,'Compara latencias p95 a igual carga. Recibes p95 MVC, p95 reactivo y errores reactivos. Prefiere reactivo solo si es más rápido y sin errores.',
      'y<x && z==0 ? "reactivo" : "MVC"','120 80 0~reactivo;120 80 1~MVC;70 80 0~MVC;100 100 0~MVC','Mantén la carga constante y descarta regresiones antes de comparar percentiles. Esta política mide el caso concreto.')
    s(52,'Solicita x valores (1 a 10) de un Flux de diez con demanda inicial cero en StepVerifier. Cancela después y muestra la cantidad recibida.',
      '!reactor.test.StepVerifier.create(flujo,0).thenRequest(x).expectNextCount(x).thenCancel().verify(java.time.Duration.ofSeconds(2));\nSystem.out.println(contador.get());','1~1;10~10;4~4;2~2','El verificador controla la demanda del suscriptor. El contador observa cuántas señales llegaron realmente.',
      'var contador=new java.util.concurrent.atomic.AtomicInteger();\nvar flujo=Flux.range(1,10).doOnNext(n -> contador.incrementAndGet());','thenRequest')
    s(53,'Añade al flujo un checkpoint cuyo nombre venga en a[0]. Provoca el error y muestra si alguna excepción suprimida contiene la etiqueta.',
      '!try { flujo.checkpoint(a[0]).block(); }\ncatch(RuntimeException e) {\n    System.out.println(Arrays.stream(e.getSuppressed()).anyMatch(t -> t.getMessage().contains(a[0])));\n}', 'feria-kakariko~true;g-2~true;torre-5~true','Reactor incorpora la etiqueta al diagnóstico en la excepción suprimida. Inserta el punto después de la operación que puede fallar.',
      'var flujo=Mono.error(new IllegalStateException("Sin stock"));',r'\.checkpoint\(')
    s(54,'Activa el diagnóstico global antes de crear un Mono del argumento. Imprime su valor y restaura siempre el hook en finally.',
      '!Hooks.onOperatorDebug();\ntry { System.out.println(Mono.just(a[0]).block()); }\nfinally { Hooks.resetOnOperatorDebug(); }','A~A;prueba~prueba;Orni~Orni;9~9','El hook necesita observar el ensamblado. Libera la configuración aunque falle la suscripción.',patron=r'(?s)onOperatorDebug.*Mono.*finally.*resetOnOperatorDebug')

    # En estas prácticas los argumentos son mediciones y trazas de eventos del mercado.
    def serie(prefijo,tabla):
        for i,linea in enumerate(tabla.strip().splitlines(),1):
            partes=linea.split('|')
            leccion(prefijo+f'{i:02}',*(p.replace('¬','|').replace('¶','\n') for p in partes))
    serie("E", """
Suma en milisegundos las fases consecutivas del viaje.|Arrays.stream(a).mapToLong(Long::parseLong).sum()|15 40 90 5~150;~0;5 10~15;0 25 0~25|Una petición espera cada fase previa. El camino paralelo se mediría por la última rama que termine.
Calcula concurrencia media para tasa x por segundo y duración y en ms. Imprime el decimal.|x * (y / 1000.0)|200 50~10.0;10 150~1.5;0 22~0.0;10 200~2.0|La ley de Little requiere unidades coherentes y un flujo estable. Divide milisegundos por mil usando decimales.
Dimensiona la tasa punta para x solicitudes diarias y multiplicador y. Redondea el resultado hacia arriba.|(long)Math.ceil(x * (double)y / 86400)|8640000 3~300;1 1~1;0 4~0;43200 3~2|Convierte el día a segundos y evita truncar antes de aplicar el multiplicador.
Devuelve el máximo caudal con x puestos de capacidad y y almacén compartido de capacidad z, sin caché.|Math.min((long)x*y,z)|3 80 120~120;1 80 120~80;0 80 120~0;5 100 120~120|La etapa más lenta impone el límite global. Aumentar el número de puestos solo mejora la primera etapa.
Elige el índice desde cero del servidor con menos conexiones. Desempata por orden de llegada.|!int mejor=0;¶for(int i=1;i<a.length;i++) if(Integer.parseInt(a[i])<Integer.parseInt(a[mejor])) mejor=i;¶System.out.println(mejor);|8 2 5~1;4 4~0;9 3 0~2;2~0|Inicializa con el primer servidor y reemplaza la elección únicamente si la carga disminuye.
Cada token servidor:pedido llega a una réplica. Cuenta pedidos únicos del mercado sin importar qué réplica los atendió.|Arrays.stream(a).map(s -> s.split(":")[1]).distinct().count()|A:1 B:1~1;A:1 B:2~2;~0;A:1 B:1 B:2~2|La clave global elimina la dependencia del servidor. En producción, el registro compartido requiere además una escritura atómica.
Calcula lecturas de origen para x solicitudes y acierto del y por ciento, truncando el número de aciertos.|x - (long)x*y/100|240 75~60;3 50~2;7 100~0;8 0~8|Los fallos son el complemento del número entero de aciertos. Redondear ambos porcentajes perdería peticiones.
Produce una URL pública /assets/nombre?v=versión para iconos. Si el primer argumento es privado devuelve no-store. Siguen nombre y versión.|a[0].equals("publico") ? "/assets/"+a[1]+"?v="+a[2] : "no-store"|publico arco.svg 2~/assets/arco.svg?v=2;privado r 3~no-store;publico sal.png 5~/assets/sal.png?v=5;privado ficha 4~no-store|La versión cambia la identidad de la imagen almacenada. Los datos de viajeros no deben pasar al caché público.
Aplica una compra de y sobre stock x solo si hay existencias y el recibo se pudo guardar (z=1). Devuelve stock/recibos.|x>=y && z==1 ? (x-y)+"/1" : x+"/0"|2 1 1~1/1;2 3 1~2/0;5 2 0~5/0;1 1 1~0/1|El descuento y el recibo pertenecen a la misma transacción. Un fallo revierte ambos efectos.
Filtra por aldea y rango inclusivo de precios x implícito en los parámetros aldea mínimo máximo. Las fichas restantes son aldea:precio. Cuenta coincidencias.|Arrays.stream(a).skip(3).map(s -> s.split(":")).filter(p -> p[0].equals(a[0])).mapToInt(p -> Integer.parseInt(p[1])).filter(n -> n>=y && n<=z).count()|K 2 5 K:2 K:5 T:3~2;A 1 3 B:2~0;K 1 1~0;A 2 2 A:2~1|La igualdad fija un prefijo del índice. Después se recorre un tramo contiguo de precios.
Compacta registros clave:valor en orden cronológico. Conserva la última versión de cada clave y muestra el mapa ordenado.|!var datos=new TreeMap<String,String>();¶for(String fila:a){ String[] p=fila.split(":"); datos.put(p[0],p[1]); }¶System.out.println(datos);|A:1 A:2~{A=2};B:1 A:4~{A=4, B=1};~{};X:3 X:9 X:2~{X=2}|La versión más reciente reemplaza a las anteriores al recorrer las escrituras desde la más antigua.
Elige replica si su versión y alcanza la versión requerida x. En otro caso elige primario.|y>=x ? "replica" : "primario"|7 6~primario;7 7~replica;7 8~replica;0 0~replica|La versión de la última escritura del cliente marca un mínimo para la lectura.
Cada argumento es una partición elegida para una venta. Informa el máximo de ventas acumuladas en una sola partición.|Arrays.stream(a).collect(Collectors.groupingBy(k -> k,Collectors.counting())).values().stream().mapToLong(Long::longValue).max().orElse(0)|A A A B~3;A B~1;~0;B B A A~2|Agrupa por destino y conserva el mayor recuento. La media ocultaría una partición saturada.
Encuentra el sucesor horario de la clave x en el anillo con nodos 20,60,80. Incluye el nodo exacto y vuelve al primero al pasar 80.|Optional.ofNullable(nodos.ceiling(x)).orElse(nodos.first())|55~60;80~80;81~20;1~20|La búsqueda en un árbol ordenado devuelve el primer nodo mayor o igual. Al final del anillo se vuelve al inicio.|var nodos=new TreeSet<>(List.of(20,60,80));
Genera x identificadores UUID aleatorios e imprime cuántos son distintos.|Stream.generate(UUID::randomUUID).limit(x).distinct().count()|10~10;0~0;1~1;150~150|Generar los valores por separado y observar su cardinalidad es un experimento. Un conjunto pequeño sin repeticiones no demuestra unicidad universal.||randomUUID
Para una operación y la presencia de autoridad (1 o 0 en segundo argumento), permite siempre leer y exige autoridad para reservar. Imprime true o false.|a[0].equals("leer") ¬¬ a[0].equals("reservar") && y==1|leer 0~true;reservar 0~false;reservar 1~true;leer 1~true|Con red dividida, una lectura de catálogo puede tolerar retraso. Reservar la última unidad exige coordinación.
Decide si y votos de x miembros constituyen mayoría estricta.|y > x/2|5 3~true;5 2~false;4 2~false;1 1~true|Dos mayorías estrictas se solapan. Empatar con la mitad no basta.
Aplica a saldo inicial x los importes restantes de izquierda a derecha. Rechaza cada cobro sin fondos e imprime el saldo.|!for(int i=1;i<a.length;i++){¶    int importe=Integer.parseInt(a[i]);¶    if(importe<=x)x-=importe;¶}¶System.out.println(x);|5 4 4~1;7 10 3~4;0 1~0;8 2 6~0|Un orden serial es una referencia para evaluar concurrencia. Relee el saldo después de cada cambio.
Identifica imágenes que quedaron sin fila. Cada argumento +id sube un objeto y =id confirma su referencia. Muestra los huérfanos ordenados.|!var objetos=new TreeSet<String>();¶for(String op:a){¶    if(op.startsWith("+")) objetos.add(op.substring(1));¶    else objetos.remove(op.substring(1));¶}¶System.out.println(objetos);|+a +b =a~[b];+a =a~[];~[];+z +a~[a, z]|Conserva los candidatos subidos y retira los que estén referenciados antes de planear la limpieza.
Calcula el coste de una consulta anidada de x aldeas con y artículos por aldea. Cuenta cada aldea y cada artículo, y responde limite si superas z.|(long)x*(1+y)>z ? "limite" : String.valueOf(x*(1+y))|3 4 15~15;3 4 14~limite;0 9 3~0;2 0 5~2|Una única petición de red puede disparar muchas operaciones internas. Presupuesta también los resultados anidados.
Cada entrega id:ok o id:fallo indica si se persistió. Imprime los identificadores confirmados sin duplicados en orden de primera persistencia.|Arrays.stream(a).filter(s -> s.endsWith(":ok")).map(s -> s.split(":")[0]).distinct().toList()|A:fallo A:ok A:ok~[A];B:fallo~[];B:ok A:ok~[B, A];~[]|Un intento fallido debe admitir reentrega. Registra el ID únicamente después de persistir.
Para x eventos publicados y offsets y,z que indican cuántos leyó cada consumidor, imprime los dos retrasos separados por /.|Math.max(0,x-y)+"/"+Math.max(0,x-z)|10 8 5~2/5;0 0 0~0/0;9 9 3~0/6;8 1 8~7/0|Cada suscripción conserva su posición. Los avisos pueden avanzar aunque las estadísticas se retrasen.
Devuelve los IDs pendientes tras el último mensaje confirmado x y hasta el más reciente y inclusive.|IntStream.rangeClosed(x+1,y).boxed().toList()|7 10~[8, 9, 10];4 4~[];0 1~[1];12 14~[13, 14]|La reanudación comienza después del ID ya confirmado. Un intervalo vacío no requiere nuevos envíos.
Calcula puestos mínimos de capacidad y para demanda x, más una réplica de reserva.|Math.ceilDiv(x,y)+1|240 80~4;241 80~5;0 80~1;1 80~2|Redondea hacia arriba antes de añadir la reserva. La pérdida de una instancia todavía debe permitir atender toda la demanda.
Recibes x permisos iniciales, y solicitudes y z permisos recargados antes de la ráfaga. Devuelve el número de rechazos.|Math.max(0,y-x-z)|20 35 0~15;2 1 0~0;0 4 1~3;5 5 0~0|Cada permiso sirve una solicitud. En esta ventana no se produce recarga durante la ráfaga.
Calcula cuántos intentos de duración y caben en un presupuesto x con pausas z entre intentos. Devuelve máximo dos.|Math.min(2,(x+z)/(y+z))|300 120 40~2;119 120 40~0;240 120 40~1;280 120 40~2|No hay pausa inicial. Para n intentos se necesitan n duraciones y solo n−1 pausas.
Calcula p95 de una serie no vacía de milisegundos por rango más cercano. Usa el elemento de posición techo(0.95 × n) contada desde uno.|!var tiempos=Arrays.stream(a).mapToInt(Integer::parseInt).sorted().toArray();¶System.out.println(tiempos[(int)Math.ceil(0.95*tiempos.length)-1]);|5 30 10~30;7~7;20 19 18 17 16 15 14 13 12 11 10 9 8 7 6 5 4 3 2 1~19;100 2~100|Ordena antes de calcular el rango y resta una unidad al convertir la posición en índice.
Aplica el contrato entre inventario y avisos. Solo emite un aviso por cada evento VentaConfirmada. Cuenta avisos.|Arrays.stream(a).filter("VentaConfirmada"::equals).count()|VentaConfirmada Fallo~1;~0;Reserva~0;VentaConfirmada VentaConfirmada~2|Una suscripción selecciona hechos del dominio por su tipo sin depender de las tablas internas.
Filtra las instancias con estado lista y devuelve sus nombres en orden de descubrimiento. Entrada nombre:estado.|Arrays.stream(a).filter(e -> e.endsWith(":lista")).map(s -> s.split(":")[0]).toList()|A:lista B:caida~[A];B:caida~[];C:lista A:lista~[C, A];~[]|La dirección de una instancia cambia. Solo las entradas preparadas participan en el reparto.
Simula una saga de reservas unitarias. Con stock inicial x y eventos +id para reservar o -id para compensar, libera únicamente reservas activas. Imprime stock.|!var activas=new HashSet<String>();¶for(int i=1;i<a.length;i++){¶    String id=a[i].substring(1);¶    if(a[i].startsWith("+")){if(x>0 && activas.add(id))x--;}¶    else if(activas.remove(id))x++;¶}¶System.out.println(x);|1 +A -A -A~1;2 +A +A~1;0 +A -A~0;3 +A +B -A~2|La retirada de una reserva activa indica que corresponde devolver una unidad. La segunda compensación no encuentra reserva.
Suma ventas únicas por ID, conservando el primer importe. Cada entrada es id:rupias.|!var ventas=new HashMap<String,Integer>();¶for(String dato:a){String[] p=dato.split(":"); ventas.putIfAbsent(p[0],Integer.valueOf(p[1]));}¶System.out.println(ventas.values().stream().mapToInt(Integer::intValue).sum());|A:16 B:16 A:16~32;X:4 X:5~4;~0;C:9~9|El cierre debe ser reproducible al reproducir el flujo. Un segundo mensaje no sustituye la primera operación.
Evalúa metadatos ya autenticados de un pase. Exige audiencia mercado, tiempo actual y y expiración z posterior. Devuelve 200 o 401.|a[0].equals("mercado") && y<z ? 200 : 401|otro 1 10~401;mercado 9 10~200;mercado 10 10~401;mercado 11 10~401|Una audiencia incorrecta invalida el uso del pase en este servicio. La expiración excluye el instante límite.
Recibes usuario autenticado y propietario del recibo. Devuelve 200 si coinciden exactamente o 404 para ocultar el recurso.|a[0].equals(a[1]) ? 200 : 404|Link Zelda~404;Link Link~200;link Link~404;Impa Impa~200|La identidad autenticada determina qué filas puede consultar el viajero. Un ID por sí solo no concede acceso.
Para un registro clave valor, sustituye los valores de token o clave por *** sin distinguir mayúsculas. Imprime clave=valor.|a[0]+"="+(Set.of("token","clave").contains(a[0].toLowerCase(Locale.ROOT)) ? "***" : a[1])|token demo~token=***;Clave muestra~Clave=***;zona K~zona=K;TOKEN a~TOKEN=***|En este vocabulario cerrado, evita registrar dos campos sensibles. En producción usa una lista explícita de campos permitidos.
Ignora las primeras x mediciones de calentamiento y cuenta las posteriores que exceden y milisegundos.|Arrays.stream(a).skip(2L+x).mapToInt(Integer::parseInt).filter(t -> t>y).count()|1 90 500 80 91~1;0 10 10 11~1;2 10 20 30~0;0 5 9 8~2|Descarta primero las dos opciones y luego las muestras de calentamiento. Un valor igual al umbral todavía cumple.
En una entrega gradual con porcentaje x, errores y por ciento y p95 z en ms, vuelve a 0 si errores >1 o p95 >300. Si cumple pasa de 5 a 25 o de 25 a 100.|y>1 ¬¬ z>300 ? 0 : x==5 ? 25 : 100|5 1 300~25;25 0 100~100;25 2 100~0;5 0 301~0|Las dos señales se evalúan antes de ampliar el tráfico. Basta una degradación para detener la promoción.
Verifica la frontera de una transacción. Acepta solo secuencias que empiecen en BEGIN, incluyan stock y recibo y terminen en COMMIT.|a.length>=4 && "BEGIN".equals(a[0]) && "COMMIT".equals(a[a.length-1]) && List.of(a).containsAll(List.of("stock","recibo"))|BEGIN stock recibo COMMIT~true;BEGIN stock COMMIT~false;stock BEGIN recibo COMMIT~false;BEGIN recibo stock COMMIT~true|Esta traza representa una transacción única. El descuento y el comprobante necesitan el mismo resultado de confirmación.
Evalúa un alias de wiki existente con caducidad x y reloj y. Si ya caducó responde 410. Permite solo destinos que comiencen por /wiki/ y devuelve 302 o 400.|y>=x ? 410 : a[2].startsWith("/wiki/") ? 302 : 400|10 9 /wiki/A~302;10 10 /wiki/B~410;9 2 /otro~400;5 0 //otro~400|Revisa la vigencia antes de servir una ruta interna canónica. La redirección temporal permite cambiarla mañana.
Obtén las tres noticias con mayor ID numérico de la mezcla de aldeas, sin repetirlas y en orden descendente.|Arrays.stream(a).map(Integer::valueOf).distinct().sorted(Comparator.reverseOrder()).limit(3).toList()|2 2 10 1 8~[10, 8, 2];1 1~[1];~[];12 9~[12, 9]|Convierte los IDs a números antes de ordenar. Elimina duplicados antes de recortar la página.
A partir del último mensaje confirmado x y una secuencia desordenada de IDs recibidos, devuelve el último ID contiguo confirmado.|!var ids=Arrays.stream(a).skip(1).map(Integer::valueOf).collect(Collectors.toSet());¶while(ids.contains(x+1))x++;¶System.out.println(x);|41 42 42 43~43;41 43~41;41 43 42~43;9 10 12~10|Conserva los mensajes adelantados en memoria. Solo avanza cuando tengas el siguiente ID, así no saltas un hueco.
""")

    serie("D", """
Construye la URL local del gateway usando el puerto x. Rechaza puertos fuera de 1 a 65535 con el mensaje invalido.|x>0 && x<=65535 ? "http://127.0.0.1:"+x+"/tienda/index.html" : "invalido"|8080~http://127.0.0.1:8080/tienda/index.html;18671~http://127.0.0.1:18671/tienda/index.html;0~invalido;65536~invalido|El navegador usa la interfaz de bucle local. Los nombres internos de Compose solo tienen significado dentro de sus redes.
Decide si todas las dependencias declaradas están healthy. Exige al menos una observación.|a.length>0 && Arrays.stream(a).allMatch("healthy"::equals)|healthy healthy~true;healthy starting~false;unhealthy~false;~false|Un proceso en marcha puede seguir inicializando datos. Espera la señal de salud de cada dependencia necesaria.
Emite stock restante/total para x existencias, y precio y z unidades solicitadas. Devuelve rechazado si z es cero o supera el stock.|z>0 && z<=x ? (x-z)+"/"+(y*z) : "rechazado"|3 16 1~2/16;2 16 2~0/32;2 16 3~rechazado;3 7 0~rechazado|El precio se multiplica por las unidades aceptadas. Una solicitud inválida debe salir antes de cambiar el inventario.
Transforma las aldeas consecutivas de una ruta en una lista de aristas dirigidas origen>destino.|IntStream.range(1,a.length).mapToObj(i -> a[i-1]+">"+a[i]).toList()|K A T~[K>A, A>T];K~[];K T~[K>T];A B A~[A>B, B>A]|Una ruta de n nodos no vacía tiene n−1 tramos. Cada llegada sirve de origen al próximo segmento.
Calcula el mínimo número de tramos entre la ruta original y un atajo directo disponible según x=1. Después de x vienen las aldeas de la ruta.|x==1 ? Math.min(1,a.length-2) : a.length-2|1 K A T~1;0 K A T~2;1 K~0;0 A B C D~3|Un tramo sin pesos cuesta una unidad. Si el origen ya es el destino no hace falta recorrer el atajo.
Procesa MERGE y DELETE de un único atajo inicialmente ausente. Indica cuántas relaciones quedan al final.|!boolean existe=false;¶for(String op:a) existe=op.equals("MERGE");¶System.out.println(existe ? 1 : 0);|MERGE MERGE~1;MERGE DELETE~0;DELETE DELETE~0;DELETE MERGE~1|Representa el vínculo con una única bandera. Repetir MERGE con la misma identidad no incrementa una cuenta.
Simula lecturas de destinos con caché inicialmente vacía y sin caducidad. Imprime la secuencia de orígenes grafo o cache separados por comas.|Arrays.stream(a).map(k -> vistos.add(k) ? "grafo" : "cache").collect(Collectors.joining(","))|T T~grafo,cache;T A T~grafo,grafo,cache;K~grafo;K K K~grafo,cache,cache|Un destino se consulta en origen solo al primer acceso. Set.add informa si la clave era nueva.|var vistos=new HashSet<String>();
Dada la hora x de escritura y el instante y de lectura en segundos, devuelve el TTL restante de una entrada de 60 segundos o -2 si ya expiró.|y-x>=60 ? -2 : 60-(y-x)|0 59~1;0 60~-2;40 40~60;15 100~-2|Redis representa una clave ausente con -2. Compara la edad con la duración y distingue el instante exacto de caducidad.
La caché empieza con una ruta de tres tramos. Procesa atajo que cambia el origen a uno e invalidar que vacía la copia. Devuelve la longitud en la siguiente lectura.|!int origen=3;¶Integer copia=3;¶for(String op:a){¶    if(op.equals("atajo")) origen=1;¶    if(op.equals("invalidar")) copia=null;¶}¶System.out.println(copia==null ? origen : copia);|atajo~3;atajo invalidar~1;invalidar~3;~3|Una escritura al grafo no cambia una copia ya almacenada. Al invalidarla, la siguiente lectura consulta el origen.
Serializa con Jackson un documento histórico con unidades y total. Recibes unidades x, precio pactado y y precio posterior z. Conserva el orden de los campos.|new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsString(new Documento(x,x*y))|2 16 20~{"unidades":2,"total":32};1 7 8~{"unidades":1,"total":7};3 8 8~{"unidades":3,"total":24};4 2 6~{"unidades":4,"total":8}|La representación persistida refleja el acuerdo del momento del pedido. JSON conserva nombres estructurados en lugar de un texto para el usuario.|record Documento(int unidades,int total) {}
Agrupa recibos id:aldea por destino y cuenta los de cada aldea una sola vez por ID. Devuelve el mapa ordenado.|!var ids=new HashSet<String>();¶var grupos=new TreeMap<String,Integer>();¶for(String dato:a){¶    var p=dato.split(":");¶    if(ids.add(p[0])) grupos.merge(p[1],1,Integer::sum);¶}¶System.out.println(grupos);|1:A 1:A 2:A~{A=2};1:T 2:A~{A=1, T=1};~{};3:K~{K=1}|Deduplica primero por clave del documento. Después, cada recibo contribuye una vez a la agrupación por destino.
Un recibo pendiente se reintenta en cada turno. Devuelve el índice desde uno del primer turno disponible (ok) o pendiente si todos fallan.|!int turno=List.of(a).indexOf("ok");¶System.out.println(turno<0 ? "pendiente" : String.valueOf(turno+1));|caida caida ok ok~3;ok~1;caida~pendiente;~pendiente|La entrega permanece en la bandeja hasta que el servicio confirma. Detén los reintentos al obtener la primera confirmación.
""")
    banco["D10"]["maven"]=True
    serie("R", """
Devuelve el destino del gateway para rutas bajo /tienda/ o /productos/. Solo se permiten estas dos familias. Usa mercado o 404.|a[0].startsWith("/tienda/") ¬¬ a[0].startsWith("/productos/") ? "mercado" : "404"|/tienda/index.html~mercado;/productos/73~mercado;/interno~404;/tiendas/a~404|El enrutamiento se hace sobre segmentos concretos. Delimita el prefijo con la barra para no confundir nombres similares.
Decide el código esperado del gateway ante una petición GET a tienda o productos con pase válido (1) o ausente (0). La tienda es pública, los productos requieren pase y el resto devuelve 404.|switch(a[0]){case "tienda" -> 200; case "productos" -> y==1 ? 200 : 401; default -> 404;}|tienda 0~200;productos 0~401;productos 1~200;interno 1~404|Distingue el acceso a los archivos públicos de la autenticación de una solicitud protegida.
Crea una cabecera X-Puesto con el primer argumento, solo para respuestas de tienda según y=1. Imprime el valor o ausente.|!var h=new org.springframework.http.HttpHeaders();¶if(y==1) h.set("X-Puesto",a[0]);¶System.out.println(Objects.toString(h.getFirst("X-Puesto"),"ausente"));|Kakariko 1~Kakariko;Tarrey 0~ausente;Hatelia 1~Hatelia;Kakariko 0~ausente|El filtro se aplica únicamente a rutas seleccionadas. Una cabecera de diagnóstico no debe actuar como credencial.
Mantén la bandeja de salida. +id guarda un evento de venta y -id confirma publicación en Kafka. Imprime pendientes en orden de alta sin duplicados.|!var pendientes=new LinkedHashSet<String>();¶for(String evento:a){¶    String id=evento.substring(1);¶    if(evento.startsWith("+"))pendientes.add(id);¶    else pendientes.remove(id);¶}¶System.out.println(pendientes);|+8 +2 -8~[2];+1 +1~[1];+2 -2~[];+8 +3~[8, 3]|El identificador estable conserva la relación con la venta. Espera la confirmación antes de retirar trabajo pendiente.
Distribuye una clave numérica x entre y particiones con módulo no negativo. Es un particionador didáctico personalizado.|Math.floorMod(x,y)|8 2~0;7 2~1;-1 3~2;0 2~0|Las claves deben dirigirse siempre a la misma partición cuando su número es estable. El particionador estándar de Kafka usa otra función.
Calcula lag de Kafka con offset final exclusivo x y siguiente offset confirmado y. Responde fuera si el confirmado supera al final.|y>x ? "fuera" : String.valueOf(x-y)|9 7~2;5 5~0;1 2~fuera;12 0~12|El offset confirmado apunta al siguiente registro pendiente. Ambos límites ya se expresan como posiciones exclusivas.
Forma la clave de tarea pedido:partición:offset con los tres argumentos.|String.join(":",a)|A 0 8~A:0:8;B 1 20~B:1:20;73 0 0~73:0:0;Z 3 5~Z:3:5|La partición y el offset localizan un registro dentro del tema. El pedido conecta el mensaje con la venta.
Para una confirmación de broker x=1 y una devolución por ausencia de ruta y=1, decide enviado solo si llegó confirmación sin devolución. En otro caso devuelve reintentar.|x==1 && y==0 ? "enviado" : "reintentar"|1 0~enviado;1 1~reintentar;0 1~reintentar;0 0~reintentar|El broker puede aceptar una publicación sin entregarla a la cola deseada. Observa también los mensajes devueltos.
Cada tarea tiene pedido:partición:offset. Cuenta paquetes únicos por pedido incluso si cambió la posición de Kafka.|Arrays.stream(a).map(t -> t.split(":")[0]).distinct().count()|A:0:1 A:0:2~1;A:0:1 B:0:2~2;~0;X:1:3 X:1:3 X:2:9~1|La identidad de negocio del paquete es el pedido. Reenviar un evento puede cambiar su offset.
Simula un circuito inicialmente cerrado que se abre tras tres fallos seguidos. ok reinicia la racha solo mientras está cerrado. Devuelve OPEN o CLOSED.|!int fallos=0;¶for(String evento:a){¶    fallos=evento.equals("ok") ? 0 : fallos+1;¶    if(fallos==3) break;¶}¶System.out.println(fallos==3 ? "OPEN" : "CLOSED");|f f f ok~OPEN;f f ok f~CLOSED;~CLOSED;ok f f f~OPEN|El estado abierto impide consultar el servicio. Una respuesta exitosa previa al umbral interrumpe la racha.
Un circuito abre tras tres fallos, sin recuperación durante la ráfaga. De x solicitudes fallidas, calcula cuántas rechazó sin contactar rutas.|Math.max(0,x-3)|4~1;2~0;3~0;9~6|Las primeras tres solicitudes llegan al servicio y generan el fallo. Las siguientes se rechazan localmente.
Tras abrir el circuito espera x segundos. Si y segundos ya bastan permite una sonda. Devuelve OPEN si sigue esperando o falla (z=0), CLOSED si la sonda pasa (z=1).|y>=x && z==1 ? "CLOSED" : "OPEN"|5 4 1~OPEN;5 5 1~CLOSED;5 8 0~OPEN;0 0 1~CLOSED|La pausa protege al servicio. Al terminar se permite una llamada de prueba y el resultado determina si retorna el tráfico.
""")
    banco["R03"]["maven"]=True

    def nueva(i, titulo, teoria, pregunta, correcta, falsa, ejemplo, reto, expresion, casos, clave, inicio='', patron='', ts=False):
        cap,region,tema=[(80,'Archivo de Akkala','SQL y migraciones'),(81,'Ciudadela','Contratos Spring'),(82,'Tarrey','Clientes TypeScript'),(83,'Torre de Hatelia','Entrega continua')][(i-1)//3]
        id=f'P{i:02}'
        opciones=[correcta,falsa]
        if i%2:opciones.reverse()
        f=dict(id=id,capitulo=cap,capituloTitulo=tema,region=region,titulo=titulo,tema=titulo,teoria=teoria,pregunta=pregunta,opciones=opciones,respuesta=i%2,porque=clave,reto=reto)
        banco[id]=f
        filas.append(f)
        leccion(id,reto,expresion,casos,clave,inicio,patron,mv=not ts)
        f['ejemplo']=ejemplo
        if ts:
            f.pop('maven',None)
            plantilla='const a: string[] = process.argv.slice(2);\n'+inicio+'\n'
            f.update(archivo='main.ts',inicial=plantilla+'// TODO '+reto+'\nthrow new Error("Pendiente");\n',solucion=plantilla+expresion+'\n')
    base='var db=java.sql.DriverManager.getConnection("jdbc:h2:mem:academia;MODE=PostgreSQL");\nvar q=db.createStatement();\n'
    nueva(1,'Claves de la aldea','Una clave primaria identifica una fila. Una clave foránea impide almacenar ventas de una aldea inexistente. Usar H2 en modo PostgreSQL permite practicar relaciones en memoria. El dialecto y el plan de ejecución aún deben contrastarse en PostgreSQL.',
      '¿Qué evita ventas huérfanas?','FOREIGN KEY','ORDER BY','CREATE TABLE mapa (id INT PRIMARY KEY);\nINSERT INTO mapa VALUES (8);\nLa primera sentencia define la identidad y la segunda ocupa el ID 8.',
      'Crea la tabla venta con columna pueblo que referencia aldea(id). Inserta x como pueblo. Imprime ok si existe y sin-aldea si falla la referencia.',
      '!q.execute("CREATE TABLE venta(pueblo INT REFERENCES aldea(id))");\ntry {\n    q.executeUpdate("INSERT INTO venta VALUES("+x+")");\n    System.out.println("ok");\n} catch(java.sql.SQLException e) {\n    if(!"23506".equals(e.getSQLState())) throw e;\n    System.out.println("sin-aldea");\n}',
      '1~ok;2~ok;3~sin-aldea;0~sin-aldea','El motor comprueba que la fila referenciada exista al insertar. Captura exclusivamente la violación de integridad prevista.',
      base+'q.execute("CREATE TABLE aldea(id INT PRIMARY KEY)");\nq.executeUpdate("INSERT INTO aldea VALUES(1),(2)");','(?i)REFERENCES')
    nueva(2,'Consultas JDBC parametrizadas','PreparedStatement separa el texto de la consulta y sus parámetros. Los índices de JDBC comienzan en uno. Usa setString para nombres y setInt para números. Incluso si una entrada contiene comillas se interpreta como un dato.',
      '¿Cómo enlazas el primer nombre?','setString(1,nombre)','setString(0,nombre)','SELECT * FROM venta WHERE precio > ?\nCon setInt(1, 8) se conservan los precios mayores que ocho.',
      'Consulta la suma de rupias de una aldea por nombre con PreparedStatement. Devuelve cero si no hay ventas.',
      '!try(var p=db.prepareStatement("SELECT COALESCE(SUM(rupias),0) FROM ventas WHERE aldea=?")){\n    p.setString(1,a[0]);\n    var r=p.executeQuery();\n    r.next();\n    System.out.println(r.getInt(1));\n}',
      "K~16;T~9;Z~0;O'Neil~2",'SUM devuelve NULL sin filas. COALESCE proporciona el cero. Asigna el nombre al parámetro después de preparar el SQL.',
      base+'q.execute("CREATE TABLE ventas(aldea VARCHAR, rupias INT)");\nq.execute("INSERT INTO ventas VALUES(\'K\',10),(\'K\',6),(\'T\',9),(\'O\'\'Neil\',2)");'.replace("\'","'"),'prepareStatement.*setString')
    nueva(3,'Migración del inventario','Una migración transforma el esquema existente de forma controlada. Al introducir una columna obligatoria en una tabla poblada hay que decidir qué valor recibirán las filas anteriores y si puede repetirse la operación.',
      '¿Cómo aportas un valor inicial a las filas existentes?','DEFAULT','ORDER BY','ALTER TABLE puesto ADD COLUMN region VARCHAR DEFAULT \'K\';\nEl código previo puede seguir insertando filas sin especificar región.',
      'Añade la columna stock INT NOT NULL con valor predeterminado x. Ejecuta la misma migración dos veces con IF NOT EXISTS y lee el stock del artículo existente.',
      '!for(int i=0;i<2;i++) q.execute("ALTER TABLE item ADD COLUMN IF NOT EXISTS stock INT DEFAULT "+x+" NOT NULL");\nvar r=q.executeQuery("SELECT stock FROM item");\nr.next();\nSystem.out.println(r.getInt(1));','0~0;9~9;18~18;3~3','Diseña una evolución compatible con los registros previos. La segunda aplicación debe reconocer la columna existente.',
      base+'q.execute("CREATE TABLE item(id INT PRIMARY KEY)");\nq.execute("INSERT INTO item VALUES(1)");','(?i)ALTER TABLE.*IF NOT EXISTS')
    nueva(4,'Errores uniformes de la tienda','Un manejador global con @RestControllerAdvice puede centralizar excepciones de varios controladores. ProblemDetail estandariza el estado HTTP y los detalles públicos. Excluye trazas y valores privados del mensaje.',
      '¿Qué dato puede presentarse al cliente?','Identificador público del problema','Traza completa de la base','var problema = ProblemDetail.forStatus(403);\nEl estado refleja que el usuario no tiene permiso.',
      'Construye ProblemDetail con código x y detalle a[1]. Muestra estado/detalle.',
      '!var p=ProblemDetail.forStatusAndDetail(HttpStatusCode.valueOf(x),a[1]);\nSystem.out.println(p.getStatus()+"/"+p.getDetail());',
      '404 ausente~404/ausente;409 duplicado~409/duplicado;400 cantidad~400/cantidad;422 invalido~422/invalido','El código se transforma a HttpStatusCode y el detalle se deriva del mensaje de dominio. Usa ambos accesores.',patron='ProblemDetail')
    nueva(5,'OpenAPI del bazar','Un documento OpenAPI organiza las operaciones en paths. Cada ruta contiene métodos HTTP en minúsculas y cada operación declara respuestas por código. Las llaves identifican parámetros y el nombre del parámetro debe coincidir en la declaración.',
      '¿Dónde se documenta el resultado HTTP?','responses','servers','/aldeas → get → responses → 200 representa una lista disponible.',
      'Consulta el árbol de contrato dado. Recibes ruta y método en mayúsculas. Imprime el estado documentado o ausente.',
      'paths.getOrDefault(a[0], Map.of()).getOrDefault(a[1].toLowerCase(Locale.ROOT),"ausente")','/productos GET~200;/productos POST~201;/productos DELETE~ausente;/otra GET~ausente','Resuelve primero la ruta, después normaliza el método. Sustituye claves ausentes con valores seguros.',
      'var paths=Map.of("/productos", Map.of("get","200","post","201"));')
    nueva(6,'Dependencias del puesto','Un contenedor administra objetos llamados beans. Inyectar un proveedor por constructor aísla la operación del detalle de configuración. Con un único constructor, Spring selecciona automáticamente los argumentos por tipo.',
      '¿Cómo sustituyes un proveedor en una prueba aislada?','Entregando otra implementación','Repitiendo la solicitud','record Vista(String zona) {}\nnew Vista("Orni") recibe la dependencia al construirse.',
      'Registra la tarifa y el puesto en el contexto Spring, actualízalo y calcula tarifa x por y unidades usando el bean Puesto.',
      '!try(var ctx = new org.springframework.context.annotation.AnnotationConfigApplicationContext()) {\n    ctx.registerBean(Tarifa.class, () -> new Tarifa(x));\n    ctx.registerBean(Puesto.class);\n    ctx.refresh();\n    System.out.println(ctx.getBean(Puesto.class).tarifa().valor()*y);\n}',
      '3 5~15;7 0~0;8 4~32;16 2~32','Registra ambas definiciones antes de refrescar el contexto. El contenedor resuelve la tarifa requerida por el constructor.',
      'record Tarifa(int valor) {}\nrecord Puesto(Tarifa tarifa) {}','registerBean.*getBean')
    nueva(7,'Etiquetas del puesto','HTML describe contenido. CSS selecciona elementos y les asigna estilos. TypeScript puede crear la representación a partir de datos validados. En Angular, una plantilla enlaza clases mediante [class.agotado] y evita insertar HTML de usuario.',
      '¿Qué selector apunta a una clase CSS?','.agotado','#agotado','const aviso = true;\nCon [class.aviso]="aviso" Angular añade la clase aviso.',
      'Dado el stock como entero no negativo, genera una etiqueta span de clase agotado para cero o disponible para valores mayores con el stock como contenido.',
      'const estado = stock === 0 ? "agotado" : "disponible";\nconsole.log(`<span class="${estado}">${stock}</span>`);',
      '0~<span class="agotado">0</span>;1~<span class="disponible">1</span>;12~<span class="disponible">12</span>','La función calcula primero la clase y luego interpola un número ya convertido. La plantilla debe tratar toda cadena externa como dato.',
      'const stock: number = Number(a[0]);',ts=True)
    nueva(8,'Formulario de cantidades','Un control de formulario recibe texto incluso si representa una cantidad. Convierte el texto a número y valida el tipo y el rango antes de enviar. Repite la validación en el servidor porque puede recibir otros clientes.',
      '¿Qué descarta cantidades fraccionarias?','Number.isInteger','Number.isFinite','Number.isInteger(1.5) devuelve false aunque el valor sea finito.',
      'Comprueba si la cantidad recibida es un entero de 1 a 10 inclusive. Muestra true o false.',
      'console.log(Number.isInteger(n) && n >= 1 && n <= 10);',
      '0~false;1~true;2.5~false;10~true;11~false;hola~false','Un rango por sí solo aceptaría valores con parte decimal. Verifica también que sea entero.',
      'const n: number = Number(a[0]);',ts=True)
    nueva(9,'Estado inmutable del carrito','Un reductor recibe estado y acción y devuelve la siguiente versión del estado. Mantener el valor anterior permite reproducir acciones y evita modificar referencias compartidas en componentes Angular.',
      '¿Cómo se crea una copia superficial de una lista?','[...actual]','actual','const otra = [...lista, "arco"];\nEl contenido previo sigue disponible para deshacer.',
      'Calcula el saldo final de un carrito que empieza vacío. Cada argumento suma o resta unidades. El saldo se limita a cero tras cada acción.',
      'const total = cambios.reduce((s, n) => Math.max(0, s + n), 0);\nconsole.log(total);',
      '1 -3 2~2;~0;2 4 -1~5;-1~0','La restricción se aplica en cada transición. Si solo se aplicara al final, una retirada inválida descontaría compras futuras.',
      'const cambios: number[] = a.map(Number);','reduce',ts=True)
    nueva(10,'Compuertas de CI','Una canalización de integración continua automatiza tareas repetibles sobre cada revisión. Una dependencia explícita entre etapas impide empaquetar una revisión que falla. El despliegue continuo añade promoción entre ambientes.',
      '¿Dónde se detiene una canalización con una prueba fallida?','Antes de publicar el artefacto','Después de promover a producción','Compilar → Pruebas → Paquete. Si el segundo paso falla, el tercero queda bloqueado.',
      'Recibes resultados en orden de compilación, pruebas y análisis. Devuelve el primer índice desde uno que difiere de ok o publicar.',
      '!for(int i=0;i<a.length;i++){\n    if(!a[i].equals("ok")){System.out.println(i+1); return;}\n}\nSystem.out.println("publicar");','ok ok ok~publicar;fallo ok ok~1;ok fallo fallo~2;ok ok fallo~3','El primer fallo es la causa prioritaria. Evita promover cualquier revisión cuando una comprobación obligatoria no se completó.')
    nueva(11,'Presupuesto de errores','Un SLO define un objetivo medible de servicio durante una ventana. Para un 99 por ciento de éxito se tolera a lo sumo una solicitud fallida por cada cien. Cuando se agota el presupuesto se prioriza la fiabilidad.',
      '¿Cuántos fallos admite un objetivo de 99 % sobre mil peticiones?','10','100','Sobre 250 solicitudes se admiten dos fallos. Tres fallos ya representan 1,2 %.',
      'Recibes solicitudes x y fallos y. Calcula cuántos fallos más admite el objetivo del 99 %, con mínimo cero.',
      'Math.max(0,x/100-y)','1000 3~7;99 0~0;200 3~0;500 5~0','Trunca la capacidad al número entero de fallos tolerables y descuenta los ya consumidos.')
    nueva(12,'Trazas de la caravana','Una traza agrupa operaciones de una misma solicitud. Cada span identifica un tramo y su duración. En ramas concurrentes domina la más larga porque el siguiente paso espera a todas. Una suma de duraciones puede contar el mismo tiempo dos veces.',
      'Dos ramas paralelas tardan 10 y 20 ms. ¿Cuánto espera la unión?','20 ms','30 ms','Si el gateway tarda 6 ms y sus ramas tardan 5 y 8, el cierre ocurre a los 14 ms.',
      'Calcula duración total de la puerta x seguida de dos ramas simultáneas y y z en milisegundos.',
      'x+Math.max(y,z)','5 20 10~25;0 7 8~8;2 0 0~2;3 8 8~11','Suma el tramo serial una vez y añade la duración de la rama más lenta.')

