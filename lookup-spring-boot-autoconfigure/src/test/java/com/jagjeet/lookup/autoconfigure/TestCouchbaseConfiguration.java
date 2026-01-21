package com.jagjeet.lookup.autoconfigure;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.data.couchbase.config.AbstractCouchbaseConfiguration;
import org.springframework.data.couchbase.repository.config.EnableCouchbaseRepositories;

@TestConfiguration
@EnableCouchbaseRepositories(basePackages = "com.jagjeet.lookup.core.repository")
public class TestCouchbaseConfiguration extends AbstractCouchbaseConfiguration {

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