package com.jagjeet.lookup.core.initializer;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.couchbase.core.CouchbaseOperations;
import org.springframework.data.couchbase.repository.config.RepositoryOperationsMapping;

@TestConfiguration
public class CouchbaseRepositoryTestConfig {

    @Bean
    RepositoryOperationsMapping couchbaseRepositoryOperationsMapping(
            CouchbaseOperations couchbaseOperations
    ) {
        RepositoryOperationsMapping mapping =
                new RepositoryOperationsMapping(couchbaseOperations);

        mapping.setDefault(couchbaseOperations);

        return mapping;
    }
}
