package com.example.productservice.config;

import org.redisson.api.RedissonClient;
import org.redisson.spring.cache.CacheConfig;
import org.redisson.spring.cache.RedissonSpringCacheManager;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;
import java.util.Map;

@Configuration(proxyBeanMethods = false)
@EnableCaching
public class CacheConfiguration {

    @Bean
    public CacheManager cacheManager(RedissonClient redissonClient) {
        Map<String, CacheConfig> cacheConfigs = Map.of(
                "products", new CacheConfig(Duration.ofMinutes(1).toMillis(), 0)
        );
        CacheManager redissonCacheManager = new RedissonSpringCacheManager(redissonClient, cacheConfigs);
        return new LearningCacheManager(redissonCacheManager);
    }
}
