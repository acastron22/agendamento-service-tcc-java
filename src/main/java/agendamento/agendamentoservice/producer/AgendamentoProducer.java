package agendamento.agendamentoservice.producer;

import agendamento.agendamentoservice.model.AgendamentoCriadoEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class AgendamentoProducer {

    private final KafkaTemplate<String, AgendamentoCriadoEvent> kafkaTemplate;

    public AgendamentoProducer(KafkaTemplate<String, AgendamentoCriadoEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void enviarEvento(AgendamentoCriadoEvent evento) {
        System.out.println("Enviando evento para Kafka: " + evento.getEventId());
        kafkaTemplate.send("agendamentos-criados", evento);
    }}
