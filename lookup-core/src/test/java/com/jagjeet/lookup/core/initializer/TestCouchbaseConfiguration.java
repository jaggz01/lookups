package com.jagjeet.lookup.core.initializer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.jagjeet.lookup.core.api.DefaultLookupAPI;
import com.jagjeet.lookup.core.repository.LookupRepository;
import com.jagjeet.lookup.core.service.LookupService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.data.couchbase.config.AbstractCouchbaseConfiguration;
import org.springframework.data.couchbase.core.convert.CouchbaseCustomConversions;
import org.springframework.data.couchbase.core.convert.MappingCouchbaseConverter;
import org.springframework.data.couchbase.core.mapping.CouchbaseMappingContext;
import org.springframework.data.couchbase.repository.config.EnableCouchbaseRepositories;

@TestConfiguration
@EnableCouchbaseRepositories(basePackages = "com.jagjeet.lookup.core.repository")
public class TestCouchbaseConfiguration extends AbstractCouchbaseConfiguration {

    @Bean
    public LookupService lookupService(LookupRepository lookupRepository, ObjectMapper objectMapper) {
        return new LookupService(lookupRepository, objectMapper);
    }

    @Bean
    public DefaultLookupAPI defaultLookupAPI(LookupService lookupService) {
        return new DefaultLookupAPI(lookupService);
    }

    @Bean
    @ConditionalOnClass( {MappingCouchbaseConverter.class} )
    public MappingCouchbaseConverter getMappingCouchbaseConverter(CouchbaseMappingContext couchbaseMappingContext,
                                                                  CouchbaseCustomConversions couchbaseCustomConversions) {
        return new MappingCouchbaseConverter(couchbaseMappingContext, null, couchbaseCustomConversions);
    }

    @Bean
    @Primary
    public ObjectMapper lookupObjectMapper() {
        return JsonMapper.builder()
                .build();
    }

    @Override
    public String getConnectionString() {
        return "localhost";
    }

    @Override
    public String getUserName() {
        return "Administrator";
    }

    @Override
    public String getPassword() {
        return "admin123";
    }

    @Override
    public String getBucketName() {
        return "lookups";
    }
    @Bean
    @ConditionalOnMissingBean(CacheManager.class)
    public CacheManager cacheManager() {
        CaffeineCacheManager cacheManager = new CaffeineCacheManager();
        cacheManager.setCaffeine(Caffeine.from("expireAfterWrite=PT300S"));
        return cacheManager;
    }
}