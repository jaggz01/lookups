package com.jagjeet.lookup.core.initializer;

import com.jagjeet.lookup.core.repository.LookupRepository;
import com.jagjeet.lookup.core.service.LookupService;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.couchbase.config.AbstractCouchbaseConfiguration;
import org.springframework.data.couchbase.repository.config.EnableCouchbaseRepositories;
import org.testcontainers.couchbase.BucketDefinition;
import org.testcontainers.couchbase.CouchbaseContainer;
import org.testcontainers.junit.jupiter.Testcontainers;

@Testcontainers
public abstract class CouchbaseTestContainerBase extends AbstractCouchbaseConfiguration {

    protected static CouchbaseContainer couchbase;

    protected static final String BUCKET = "lookups";
    protected static final String USERNAME = "Administrator";
    protected static final String PASSWORD = "password";

    @Override
    public String getConnectionString() {
        return "localhost";
    }

    @Override
    public String getUserName() {
        return USERNAME;
    }

    @Override
    public String getPassword() {
        return PASSWORD;
    }

    @Override
    public String getBucketName() {
        return BUCKET;
    }

    @BeforeAll
    static void startCouchbase() {
        couchbase =
                new CouchbaseContainer("couchbase/server:7.2.0")
                        .withCredentials(USERNAME, PASSWORD)
                        .withBucket(new BucketDefinition(BUCKET));

        couchbase.start();

        // Very important: wait for bucket & services to settle
        waitForCouchbaseReady();
    }

    @AfterAll
    static void stopCouchbase() {
        couchbase.stop();
    }

    private static void waitForCouchbaseReady() {
        try {
            Thread.sleep(7_000); // Couchbase takes time
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
