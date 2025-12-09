package com.jagjeet.lookup.core.repository;

import com.couchbase.client.java.Cluster;
import com.couchbase.client.java.ClusterOptions;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jagjeet.lookup.core.domain.LookupEntry;
import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import com.jagjeet.lookup.core.domain.record.LookupKey;
import com.jagjeet.lookup.core.initializer.CouchbaseTestContainerBase;
import com.jagjeet.lookup.core.initializer.TestCouchbaseConfiguration;
import com.jagjeet.lookup.core.service.LookupService;
import lombok.Data;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestCouchbaseConfiguration.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LookupRepositoryTest {

    @Autowired
    LookupRepository lookupRepository;

    @Autowired
    LookupService lookupService;

    @Autowired
    ObjectMapper objectMapper;

    @BeforeAll
    void saveMockData() throws JsonProcessingException {
        Cluster cluster = Cluster.connect("localhost", ClusterOptions.clusterOptions("Administrator", "admin123"));
        cluster.bucket("lookups");
        cluster.waitUntilReady(Duration.ofSeconds(3_000));

        JsonNode jsonNode = objectMapper.readTree("{\"name\":\"John Doe\"}");
        LookupEntry entry =  new LookupEntry();
        entry.setJsonNode(jsonNode);
        entry.setVersion(1L);

        Map<String, LookupEntry> value = new HashMap<>();
        value.put("users", entry);

        LookupNamespaceDoc lookupNamespaceDoc = new LookupNamespaceDoc();
        lookupNamespaceDoc.setNamespace("user-namespace");
        lookupNamespaceDoc.setValue(value);

        lookupRepository.save(lookupNamespaceDoc);
    }

    @Test
    void testGetNameSpaceKeyOperation() throws JsonProcessingException {
        User user = new User();
        user.setName("John Doe");
        Assertions.assertEquals(lookupService.get(new LookupKey("user-namespace",  "users"), User.class), Optional.of(user));
    }

    @Test
    void testGetAllInNamespace() throws JsonProcessingException {
        JsonNode jsonNode = objectMapper.readTree("{\"name\":\"John Doe\"}");
        LookupEntry lookupEntry = new LookupEntry();
        lookupEntry.setJsonNode(jsonNode);
        lookupEntry.setVersion(1L);

        Map<String, LookupEntry> allInNamespace = lookupService.getAllInNamespace(new LookupKey("user-namespace", "users"));
        Assertions.assertEquals(1, allInNamespace.size());
        Assertions.assertEquals(lookupEntry.getJsonNode(), allInNamespace.get("users").getJsonNode());
    }

    @Test
    void testSave() {
        User user = new User();
        user.setName("Christopher Julian");
        lookupService.save(new LookupKey("user-namespace", "users"), user);
        Assertions.assertEquals(lookupService.get(new LookupKey("user-namespace",  "users"), User.class), Optional.of(user));
    }

    @Data
    static class User{
        public String name;
    }
}
