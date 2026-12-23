package com.estudo.livetest.messaging.venda;

import com.estudo.livetest.applicationservice.venda.AdicionarItemVendaApplicationService;
import com.estudo.livetest.config.KafkaConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class AdicionarItemVendaConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(AdicionarItemVendaConsumer.class);

    private final AdicionarItemVendaApplicationService service;

    public AdicionarItemVendaConsumer(AdicionarItemVendaApplicationService service) {
        this.service = service;
    }

    // Sem try/catch de propósito: se der erro, a exceção sobe e o DefaultErrorHandler decide
    // (tenta de novo ou manda para a DLT). No original o catch engole o erro e a mensagem se perde.
    @KafkaListener(topics = KafkaConfig.TOPICO_ITEM)
    public void consume(AdicionarItemVendaMessage message) {
        LOGGER.info("recebido {}", message);
        service.executar(message.vendaId(), message.produtoId(), message.quantidade());
    }
}
