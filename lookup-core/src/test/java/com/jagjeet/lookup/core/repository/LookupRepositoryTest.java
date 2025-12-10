package com.jagjeet.lookup.core.repository;

import com.couchbase.client.java.Cluster;
import com.couchbase.client.java.ClusterOptions;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jagjeet.lookup.core.domain.LookupEntry;
import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import com.jagjeet.lookup.core.domain.record.LookupKey;
import com.jagjeet.lookup.core.initializer.TestCouchbaseConfiguration;
import com.jagjeet.lookup.core.service.LookupService;
import lombok.Data;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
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

    private final String USER_NAMESPACE = "user-namespace";

    static void connectCluster() {
        Cluster cluster = Cluster.connect("localhost", ClusterOptions.clusterOptions("Administrator", "admin123"));
        cluster.bucket("lookups");
        cluster.waitUntilReady(Duration.ofSeconds(3_000));
    }

    @BeforeAll
    void saveMockData() throws JsonProcessingException {
        connectCluster();

        User user = new User();
        user.setName("John Doe");

        LookupEntry lookupEntry = new LookupEntry();
        lookupEntry.setVersion(1L);
        lookupEntry.setJsonNode(objectMapper.valueToTree(user));

        LookupNamespaceDoc lookupNamespaceDoc = new LookupNamespaceDoc();
        lookupNamespaceDoc.setNamespace(USER_NAMESPACE);
        lookupNamespaceDoc.setMap(Map.of("john_user", user));

        lookupRepository.save(lookupNamespaceDoc);

    }

    @Test
    void testGetNameSpaceKeyOperation() throws JsonProcessingException {
        User user = new User();
        user.setName("John Doe");
        Assertions.assertEquals(lookupService.get(new LookupKey(USER_NAMESPACE,  "john_user"), User.class), Optional.of(user));
    }

    @Test
    void testGetAllInNamespace() throws JsonProcessingException {
        JsonNode jsonNode = objectMapper.readTree("{\"name\":\"John Doe\"}");
        LookupEntry lookupEntry = new LookupEntry();
        lookupEntry.setJsonNode(jsonNode);
        lookupEntry.setVersion(1L);

        Map<String, Object> allInNamespace = lookupService.getAllInNamespace(new LookupKey(USER_NAMESPACE, "john_user"));
        Assertions.assertEquals(jsonNode, allInNamespace.get("john_user"));
    }

    @Test
    void testSave() {
        User user = new User();
        user.setName("Christopher Julian");
        lookupService.save(new LookupKey(USER_NAMESPACE, "christopher_user"), user);
        Assertions.assertEquals(lookupService.get(new LookupKey(USER_NAMESPACE,  "christopher_user"), User.class), Optional.of(user));
    }

    @Data
    static class User{
        public String name;
    }

    @Test
    void testSaveList() {
        List<String> listMovies = new ArrayList<>();
        listMovies.add("Interstellar");
        listMovies.add("The man of steel");
        listMovies.add("Ford v ferrari");
        LookupKey lookupKey = new LookupKey("movie-namespace", "favorite-movies");
        lookupService.save(lookupKey, listMovies);

        Map<String,Object> namespacedoc = lookupService.getAllInNamespace(lookupKey);
        Assertions.assertEquals( listMovies, ((LookupEntry)namespacedoc.get("favorite-movies")).getValue());
    }
}
