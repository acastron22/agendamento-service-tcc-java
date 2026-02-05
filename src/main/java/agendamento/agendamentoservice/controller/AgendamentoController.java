package agendamento.agendamentoservice.controller;

import agendamento.agendamentoservice.model.AgendamentoCriadoEvent;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import agendamento.agendamentoservice.producer.AgendamentoProducer;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/agendamentos")
public class AgendamentoController {

    private final AgendamentoProducer producer;

    public AgendamentoController(AgendamentoProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public void criarAgendamento(@RequestBody AgendamentoCriadoEvent evento) {
        evento.setEventId(UUID.randomUUID().toString());
        evento.setEventType("AGENDAMENTO_CRIADO");
        evento.setEventDate(LocalDateTime.now());

        producer.enviarEvento(evento);
    }

}
