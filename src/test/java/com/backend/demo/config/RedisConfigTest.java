package com.backend.demo.config;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;

@ExtendWith(MockitoExtension.class)
class RedisConfigTest {

    @Mock
    private RedisConnectionFactory redisConnectionFactory;

    private final RedisConfig redisConfig = new RedisConfig();

    @Test
    void redisTemplateTest() {
        RedisTemplate<String, Object> template = redisConfig.redisTemplate(redisConnectionFactory);
        Assertions.assertNotNull(template);
        Assertions.assertEquals(redisConnectionFactory, template.getConnectionFactory());
        Assertions.assertNotNull(template.getKeySerializer());
        Assertions.assertNotNull(template.getValueSerializer());
    }

    @Test
    void cacheManagerTest() {
        RedisCacheManager cacheManager = redisConfig.cacheManager(redisConnectionFactory);
        Assertions.assertNotNull(cacheManager);
        Assertions.assertNotNull(cacheManager.getCacheConfigurations());
    }
}