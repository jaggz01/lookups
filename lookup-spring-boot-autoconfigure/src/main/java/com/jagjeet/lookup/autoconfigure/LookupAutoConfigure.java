package com.jagjeet.lookup.autoconfigure;

import com.github.benmanes.caffeine.cache.Caffeine;
import com.jagjeet.lookup.properties.LookupProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@EnableConfigurationProperties(LookupProperties.class)
@ConditionalOnProperty(prefix = "lookup", name = "cacheEnabled", havingValue = "true")
@RequiredArgsConstructor
public class LookupAutoConfigure {

    private final LookupProperties properties;

    @Bean
    @ConditionalOnMissingBean(CacheManager.class)
    public CacheManager cacheManager() {
        CaffeineCacheManager cacheManager = new CaffeineCacheManager();
        cacheManager.setCaffeine(Caffeine.from(properties.getCaffeineSpec()));
        return cacheManager;
    }
}
