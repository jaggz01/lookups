package com.jagjeet.lookup.core.initializer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.jagjeet.lookup.core.repository.LookupRepository;
import com.jagjeet.lookup.core.service.LookupService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.test.context.TestConfiguration;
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
    @ConditionalOnClass( {MappingCouchbaseConverter.class} )
    public MappingCouchbaseConverter getMappingCouchbaseConverter(CouchbaseMappingContext couchbaseMappingContext,
                                                                  CouchbaseCustomConversions couchbaseCustomConversions) {
        return new MappingCouchbaseConverter(couchbaseMappingContext, null, couchbaseCustomConversions);
    }

/*    @Bean
    public Jackson2ObjectMapperBuilderCustomizer blockUnsafeModules() {
        return builder -> builder.modulesToInstall(modules ->
                modules.removeIf(m ->
                        m.getClass().getName().contains("Afterburner") ||
                                m.getClass().getName().contains("Blackbird")
                )
        );
    }*/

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
}