
package com.jagjeet.lookup.core.repository;

import com.couchbase.client.java.Cluster;
import com.couchbase.client.java.ClusterOptions;
import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import com.jagjeet.lookup.core.initializer.TestCouchbaseConfiguration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.couchbase.test.autoconfigure.DataCouchbaseTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.Duration;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataCouchbaseTest
@ContextConfiguration(classes = TestCouchbaseConfiguration.class)
@ExtendWith(SpringExtension.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class LookupRepositoryTest {

    @Autowired
    LookupRepository lookupRepository;

    @BeforeAll
    public void init() {
        connectCluster();
    }

    static void connectCluster() {
        Cluster cluster = Cluster.connect("localhost", ClusterOptions.clusterOptions("Administrator", "admin123"));
        cluster.bucket("lookups");
        cluster.waitUntilReady(Duration.ofSeconds(3_000));
    }

    @Test
    void saveAndFindById_ShouldReturnCorrectDocument() {
        LookupNamespaceDoc doc = new LookupNamespaceDoc();
        doc.setNamespace("test-ns");
        doc.setMap(Map.of("key1", "value1"));

        lookupRepository.save(doc);

        Optional<LookupNamespaceDoc> found = lookupRepository.findById("test-ns");
        assertTrue(found.isPresent());
        assertEquals("value1", found.get().getMap().get("key1"));
    }

    @Test
    void existsById_ShouldReturnTrueAfterSave() {
        LookupNamespaceDoc doc = new LookupNamespaceDoc();
        doc.setNamespace("ns-exists");
        doc.setMap(Map.of("k", "v"));

        lookupRepository.save(doc);
        assertTrue(lookupRepository.existsById("ns-exists"));
    }
}
