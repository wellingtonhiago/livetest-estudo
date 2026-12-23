package com.estudo.livetest.config;

import com.estudo.livetest.domain.produto.Produto;
import com.estudo.livetest.domain.produto.ProdutoService;
import org.springframework.boot.autoconfigure.cache.RedisCacheManagerBuilderCustomizer;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext.SerializationPair;

import java.time.Duration;

@Configuration
// TODO Etapa 6: anote com @EnableCaching (sem isso, @Cacheable é ignorado em silêncio)
public class CacheConfig {

    // TODO Etapa 6: crie um @Bean RedisCacheManagerBuilderCustomizer que configure o cache "produtos":
    //    TTL de 10 minutos e valor em JSON com Jackson2JsonRedisSerializer<>(Produto.class)
}
