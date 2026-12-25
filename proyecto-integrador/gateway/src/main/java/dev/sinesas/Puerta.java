package dev.sinesas;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.*;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;

@SpringBootApplication
public class Puerta {
    public static void main(String[] args){SpringApplication.run(Puerta.class,args);}
    @Bean org.springframework.web.server.WebFilter soloLocal(){
        return (exchange,chain)->{
            var host=exchange.getRequest().getHeaders().getHost();
            if(host!=null && ("127.0.0.1".equals(host.getHostString()) || "localhost".equalsIgnoreCase(host.getHostString())))
                return chain.filter(exchange);
            exchange.getResponse().setStatusCode(org.springframework.http.HttpStatus.FORBIDDEN);
            return exchange.getResponse().setComplete();
        };
    }
    // Solo el gateway publica un puerto. El mercado sigue verificando el pase.
    @Bean RouteLocator rutas(RouteLocatorBuilder b){
        return b.routes()
          .route("tienda",r->r.path("/tienda/**").and().method(HttpMethod.GET,HttpMethod.HEAD)
             .filters(f->f.preserveHostHeader().setResponseHeader("X-Hyrule-Gateway","tienda")).uri("http://mercado:8080"))
          .route("pases",r->r.path("/pases").and().method(HttpMethod.POST)
             .filters(f->f.preserveHostHeader().setResponseHeader("X-Hyrule-Gateway","pases")).uri("http://mercado:8080"))
          .route("catalogo",r->r.path("/productos","/productos/**")
             .filters(f->f.preserveHostHeader().setResponseHeader("X-Hyrule-Gateway","catalogo")).uri("http://mercado:8080"))
          .route("academia",r->r.path("/bow","/potion","/shrines/**","/relics/**","/csrf","/api/**")
             .filters(f->f.preserveHostHeader().setResponseHeader("X-Hyrule-Gateway","academia")).uri("http://mercado:8080"))
          .build();
    }
}
