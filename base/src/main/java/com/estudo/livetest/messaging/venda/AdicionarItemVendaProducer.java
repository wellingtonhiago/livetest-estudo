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
        // TODO Etapa 5: kafkaTemplate.send(TOPICO, CHAVE, mensagem). A chave é o vendaId: mesma venda,
        //    mesma partição, ordem garantida
        //    use .whenComplete((resultado, erro) -> ...) para logar sucesso ou falha
        throw new UnsupportedOperationException("Etapa 5: escreva este método");
    }
}
