package com.estudo.livetest.config;

import com.estudo.livetest.domain.RecursoNaoEncontradoException;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.TopicPartition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

@Configuration
public class KafkaConfig {

    public static final String TOPICO_ITEM = "adicionar-item-venda";
    public static final String TOPICO_ITEM_DLT = "adicionar-item-venda-dlt";

    @Bean
    public NewTopic topicoItem() {
        return TopicBuilder.name(TOPICO_ITEM).partitions(3).replicas(1).build();
    }

    @Bean
    public NewTopic topicoItemDlt() {
        return TopicBuilder.name(TOPICO_ITEM_DLT).partitions(3).replicas(1).build();
    }

    // Erro temporário: 3 novas tentativas, 1s entre elas. Depois vai para a DLT.
    // Erro que nunca vai passar (venda inexistente, quantidade inválida): direto para a DLT.
    @Bean
    public DefaultErrorHandler errorHandler(KafkaTemplate<?, ?> template) {
        var recoverer = new DeadLetterPublishingRecoverer(template,
                (record, ex) -> new TopicPartition(TOPICO_ITEM_DLT, record.partition()));
        var handler = new DefaultErrorHandler(recoverer, new FixedBackOff(1000L, 3));
        handler.addNotRetryableExceptions(RecursoNaoEncontradoException.class, IllegalArgumentException.class);
        return handler;
    }
}
