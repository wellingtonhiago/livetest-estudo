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
@EnableCaching
public class CacheConfig {

    // O padrão do Redis cache é serialização Java, que exigiria Produto implements Serializable.
    // Com JSON dá para ler o valor no redis-cli.
    @Bean
    public RedisCacheManagerBuilderCustomizer cacheDeProdutos() {
        var json = SerializationPair.fromSerializer(new Jackson2JsonRedisSerializer<>(Produto.class));
        return builder -> builder.withCacheConfiguration(ProdutoService.CACHE,
                RedisCacheConfiguration.defaultCacheConfig()
                        .entryTtl(Duration.ofMinutes(10))
                        .serializeValuesWith(json));
    }
}
