package com.estudo.livetest.messaging.venda;

import com.estudo.livetest.config.KafkaConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class AdicionarItemVendaProducer {

    private static final Logger LOGGER = LoggerFactory.getLogger(AdicionarItemVendaProducer.class);

    private final KafkaTemplate<String, AdicionarItemVendaMessage> kafkaTemplate;

    public AdicionarItemVendaProducer(KafkaTemplate<String, AdicionarItemVendaMessage> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(AdicionarItemVendaMessage message) {
        kafkaTemplate.send(KafkaConfig.TOPICO_ITEM, message.vendaId(), message)
                .whenComplete((resultado, erro) -> {
                    if (erro != null) {
                        LOGGER.error("falha ao enviar {}", message, erro);
                    } else {
                        LOGGER.info("enviado {}", message);
                    }
                });
    }
}
