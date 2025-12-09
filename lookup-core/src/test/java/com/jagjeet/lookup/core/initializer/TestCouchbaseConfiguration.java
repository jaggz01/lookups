package com.jagjeet.lookup.core.initializer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jagjeet.lookup.core.repository.LookupRepository;
import com.jagjeet.lookup.core.service.LookupService;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.couchbase.config.AbstractCouchbaseConfiguration;
import org.springframework.data.couchbase.repository.config.EnableCouchbaseRepositories;

@TestConfiguration
@EnableCouchbaseRepositories(basePackages = "com.jagjeet.lookup.core.repository")
public class TestCouchbaseConfiguration extends AbstractCouchbaseConfiguration {

    @Bean
    public LookupService lookupService(LookupRepository lookupRepository, ObjectMapper objectMapper) {
        return new LookupService(lookupRepository, objectMapper);
    }

    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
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
}