package com.estudo.livetest.config;

import io.mongock.runner.springboot.EnableMongock;
import org.springframework.context.annotation.Configuration;

// Fora da classe principal de propósito: assim testes "fatiados" (@WebMvcTest) não tentam migrar o banco.
@Configuration
@EnableMongock
public class MongockConfig {
}
