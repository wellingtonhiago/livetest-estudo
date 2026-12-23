package com.estudo.livetest;

import com.estudo.livetest.applicationservice.venda.AdicionarItemVendaApplicationService;
import com.estudo.livetest.domain.produto.ProdutoService;
import com.estudo.livetest.domain.venda.VendaNotFound;
import com.estudo.livetest.domain.venda.VendaService;
import com.estudo.livetest.messaging.venda.AdicionarItemVendaConsumer;
import com.estudo.livetest.messaging.venda.AdicionarItemVendaMessage;
import com.estudo.livetest.messaging.venda.AdicionarItemVendaProducer;
import com.estudo.livetest.repository.produto.ProdutoMongoRepository;
import com.estudo.livetest.repository.venda.VendaMongoRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@Tag("etapa5")
class Etapa5KafkaTest {

    private final AdicionarItemVendaMessage mensagem = new AdicionarItemVendaMessage("v1", "p1", 2);

    @Test
    @DisplayName("producer envia com chave = vendaId")
    @SuppressWarnings("unchecked")
    void chave() {
        KafkaTemplate<String, AdicionarItemVendaMessage> template = mock(KafkaTemplate.class);
        when(template.send("adicionar-item-venda", "v1", mensagem))
                .thenReturn(CompletableFuture.completedFuture(null));

        new AdicionarItemVendaProducer(template).send(mensagem);

        verify(template).send("adicionar-item-venda", "v1", mensagem);
    }

    @Test
    @DisplayName("consumer deixa o erro subir para o retry/DLT funcionar")
    void erroSobe() {
        var vendas = mock(VendaMongoRepository.class);
        when(vendas.findById("v1")).thenReturn(Optional.empty());
        var consumer = new AdicionarItemVendaConsumer(new AdicionarItemVendaApplicationService(
                new VendaService(vendas), new ProdutoService(mock(ProdutoMongoRepository.class))));

        assertThrows(VendaNotFound.class, () -> consumer.consume(mensagem));
    }

    @Test
    @DisplayName("o método consume está ligado com @KafkaListener")
    void anotado() throws Exception {
        assertTrue(AdicionarItemVendaConsumer.class
                .getMethod("consume", AdicionarItemVendaMessage.class)
                .isAnnotationPresent(KafkaListener.class));
    }
}
