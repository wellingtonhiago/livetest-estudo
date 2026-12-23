package com.estudo.livetest;

import com.estudo.livetest.domain.produto.Produto;
import com.estudo.livetest.domain.venda.Venda;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.data.annotation.Version;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Tag("etapa7")
class Etapa7ConcorrenciaTest {

    @Test
    @DisplayName("Venda tem um campo anotado com @Version")
    void temVersion() throws Exception {
        assertTrue(Venda.class.getDeclaredField("version").isAnnotationPresent(Version.class));
    }

    @Test
    @DisplayName("adicionarItem leva a versão lida do banco adiante")
    void preservaVersao() {
        var venda = new Venda("v1", "c1", BigDecimal.ZERO, null, 7L);
        var caneta = new Produto("p1", "Caneta", "Azul", new BigDecimal("2.50"));
        assertEquals(7L, venda.adicionarItem(caneta, 1).version());
    }
}
