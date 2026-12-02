package com.example.productservice.config;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class RedissonClientConfiguration {

    @Bean(destroyMethod = "shutdown")
    public RedissonClient redissonClient(
            @Value("${product.redis.host:localhost}") String host,
            @Value("${product.redis.port:6379}") int port) {
        Config config = new Config();
        config.useSingleServer().setAddress("redis://%s:%d".formatted(host, port));
        return Redisson.create(config);
    }
}
