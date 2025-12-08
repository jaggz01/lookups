package com.jagjeet.lookup.core.initializer;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.testcontainers.couchbase.BucketDefinition;
import org.testcontainers.couchbase.CouchbaseContainer;
import org.testcontainers.junit.jupiter.Testcontainers;

@Testcontainers
public abstract class CouchbaseTestContainerBase {

    protected static CouchbaseContainer couchbase;

    protected static final String BUCKET = "lookup-bucket";
    protected static final String USERNAME = "Administrator";
    protected static final String PASSWORD = "password";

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
