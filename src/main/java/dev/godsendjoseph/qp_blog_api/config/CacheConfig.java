package dev.godsendjoseph.qp_blog_api.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.support.NoOpCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.RedisSerializationContext.SerializationPair;
import dev.godsendjoseph.qp_blog_api.cache.JsonRedisSerializer;
import dev.godsendjoseph.qp_blog_api.dto.response.UserResponse;
import tools.jackson.databind.json.JsonMapper;

import java.time.Duration;

@Configuration
@EnableCaching
@ConditionalOnCache
public class CacheConfig {

    public static final String USERS_CACHE = "users";

    private <T> RedisCacheConfiguration jsonConfig(RedisCacheConfiguration base, JsonMapper mapper, Class<T> type) {
        return base.serializeValuesWith(
                SerializationPair.fromSerializer(new JsonRedisSerializer<>(mapper, type)));
    }

    @Bean
    @ConditionalOnProperty(name = "redis.enabled", havingValue = "true")
    public CacheManager redisCacheManager(RedisConnectionFactory connectionFactory, JsonMapper jsonMapper) {
        RedisCacheConfiguration base = RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofMinutes(10))
                .disableCachingNullValues()
                .prefixCacheNameWith("qp_spring_template_v1:");

        return RedisCacheManager.builder(connectionFactory)
                .cacheDefaults(base)
                .withCacheConfiguration(USERS_CACHE, jsonConfig(base, jsonMapper, UserResponse.class))
                .build();
    }

    @Bean
    @ConditionalOnProperty(name = "redis.enabled", havingValue = "false", matchIfMissing = true)
    public CacheManager noOpCacheManager() {
        return new NoOpCacheManager();
    }
}