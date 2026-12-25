package dev.sinesas;
import java.util.concurrent.TimeUnit;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.config.KafkaListenerEndpointRegistry;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.apache.kafka.clients.consumer.ConsumerRecord;

@SpringBootApplication
@RestController
public class Despacho {
    public static void main(String[] args){SpringApplication.run(Despacho.class,args);}
    private final RabbitTemplate rabbit;
    Despacho(RabbitTemplate rabbit){this.rabbit=rabbit;}
    @Bean Queue tareas(){return new Queue("caravana.preparar",true);}
    @Bean DefaultErrorHandler reintentos(){
        return new DefaultErrorHandler(new FixedBackOff(2000L,FixedBackOff.UNLIMITED_ATTEMPTS));
    }
    @KafkaListener(id="puente",groupId="despachos-v1",topics="ventas.v1")
    public void preparar(ConsumerRecord<String,String> evento) throws Exception {
        // El offset se confirma al retornar. Un error conserva la posición para reintentar.
        var entrega=new CorrelationData();
        String tarea=evento.key()+":"+evento.partition()+":"+evento.offset();
        rabbit.convertAndSend("","caravana.preparar",tarea,m->{
            m.getMessageProperties().setMessageId(evento.key());
            m.getMessageProperties().setDeliveryMode(MessageDeliveryMode.PERSISTENT);
            return m;
        },entrega);
        if(!entrega.getFuture().get(6,TimeUnit.SECONDS).isAck()||entrega.getReturned()!=null)
            throw new IllegalStateException("RabbitMQ no confirmó el enrutamiento");
    }
    @org.springframework.beans.factory.annotation.Autowired KafkaListenerEndpointRegistry registry;
    @GetMapping("/listo")
    ResponseEntity<Void> listo(){
        var listener=registry.getListenerContainer("puente");
        return ResponseEntity.status(listener!=null&&listener.isRunning()?200:503).build();
    }
}
