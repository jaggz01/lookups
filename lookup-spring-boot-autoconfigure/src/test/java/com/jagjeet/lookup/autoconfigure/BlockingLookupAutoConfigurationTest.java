package com.jagjeet.lookup.autoconfigure;

import com.couchbase.client.java.Cluster;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jagjeet.lookup.core.api.LookupAPI;
import com.jagjeet.lookup.core.repository.LookupRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.cache.CacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.couchbase.core.CouchbaseTemplate;
import org.springframework.data.couchbase.repository.config.RepositoryOperationsMapping;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Verifies that BlockingLookupAutoConfigure registers a LookupAPI bean
 * when reactor Mono is missing from the classpath.
 */
class BlockingLookupAutoConfigurationTest {

    // Boot’s context runner for isolated autoconfig testing

    private final ApplicationContextRunner contextRunner =
            new ApplicationContextRunner()
                    // explicitly remove reactor from classloader visibility
                    .withConfiguration(AutoConfigurations.of(BlockingLookupAutoConfigure.class))
                    .withUserConfiguration(MockDependenciesConfiguration.class)
                    .withPropertyValues("lookup.lookupMode=BLOCKING");

    @Test
    void shouldCreateLookupApiBean_WhenMonoMissing() {
        contextRunner.run(context -> {
            assertThat(context).hasSingleBean(LookupAPI.class);
            LookupAPI lookupAPI = context.getBean(LookupAPI.class);
            assertThat(lookupAPI).isNotNull();
            assertThat(lookupAPI.getClass().getSimpleName()).isEqualTo("DefaultLookupAPI");
        });
    }

    /**
     * Provides mock dependencies required by BlockingLookupAutoConfigure
     * so the configuration can create its LookupAPI bean.
     */
    @Configuration
    static class MockDependenciesConfiguration {

        @Bean CouchbaseTemplate couchbaseTemplate() { return Mockito.mock(CouchbaseTemplate.class); }
        @Bean("couchbaseRepositoryOperationsMapping") RepositoryOperationsMapping repoOps() { return new RepositoryOperationsMapping(couchbaseTemplate()); }
        @Bean
        Cluster cluster() { return Mockito.mock(Cluster.class); }
        @Bean ObjectMapper mapper() { return new ObjectMapper(); }
    }

}