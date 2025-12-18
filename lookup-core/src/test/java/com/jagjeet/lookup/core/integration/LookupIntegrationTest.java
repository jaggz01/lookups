package com.jagjeet.lookup.core.integration;

import com.couchbase.client.java.Cluster;
import com.couchbase.client.java.ClusterOptions;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jagjeet.lookup.core.api.DefaultLookupAPI;
import com.jagjeet.lookup.core.domain.LookupEntry;
import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import com.jagjeet.lookup.core.exception.LookUpWriteFailedException;
import com.jagjeet.lookup.core.exception.LookupJsonProcessingException;
import com.jagjeet.lookup.core.record.LookupKey;
import com.jagjeet.lookup.core.initializer.TestCouchbaseConfiguration;
import com.jagjeet.lookup.core.repository.LookupRepository;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.time.Duration;
import java.util.*;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestCouchbaseConfiguration.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Slf4j
public class LookupIntegrationTest {

    public static final String MOVIE_NAMESPACE = "movie-namespace";
    @Autowired
    LookupRepository lookupRepository;

    @Autowired
    DefaultLookupAPI lookupService;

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
        lookupNamespaceDoc.setMap(Map.of("john_user", objectMapper.writeValueAsString(user)));

        lookupRepository.save(lookupNamespaceDoc);

    }

    public void clearDatabase() {
        lookupService.deleteAllFromNamespace();
        log.info("Cleared all of the namespaces");
    }

    @Test
    void testGetNameSpaceKeyOperation() throws LookupJsonProcessingException {
        User user = new User();
        user.setName("John Doe");
        Optional<User> optionalUser = lookupService.get(new LookupKey(USER_NAMESPACE,  "john_user"), User.class);
        Assertions.assertTrue(optionalUser.isPresent());
        Assertions.assertEquals(optionalUser, Optional.of(user));
    }

    @Test
    void testGetAllInNamespace() throws JsonProcessingException, LookupJsonProcessingException {
        JsonNode jsonNode = objectMapper.readTree("{\"name\":\"John Doe\"}");
        Optional<User> user = lookupService.get(new LookupKey(USER_NAMESPACE, "john_user"), User.class);
        Assertions.assertTrue(user.isPresent());
        Assertions.assertEquals(jsonNode, objectMapper.valueToTree(user.get()));
    }

    @Test
    void testSave() throws LookUpWriteFailedException, LookupJsonProcessingException {
        User user = new User();
        user.setName("Christopher Julian");
        LookupKey lookupKey = new LookupKey(USER_NAMESPACE, "christopher_user");
        lookupService.save(lookupKey,  user);
        Assertions.assertEquals(lookupService.get(lookupKey, User.class), Optional.of(user));
    }

    @Data
    static class User{
        public String name;
    }

    //@Test
    void testSaveList() throws JsonProcessingException, LookUpWriteFailedException {
        List<String> listMovies = new ArrayList<>();
        listMovies.add("Interstellar");
        listMovies.add("The man of steel");
        listMovies.add("Ford v ferrari");
        LookupKey lookupKey = new LookupKey(MOVIE_NAMESPACE, "favorite-movies");
        lookupService.save(lookupKey, listMovies);

        Map<String, String> namespacedoc = lookupService.getAllInNameSpace(lookupKey);
        Assertions.assertEquals( listMovies, namespacedoc.get("favorite-movies"));
    }

    @Test
    void testGetNotExistingKey() throws  LookupJsonProcessingException {
        User user = new User();
        user.setName("Jack sparrow");

        Optional<User> user1 = lookupService.get(new LookupKey(USER_NAMESPACE, "jack_user"), User.class);
        Assertions.assertFalse(user1.isPresent());
    }

    @Test
    void testGetNotExistingNameSpace() throws  LookupJsonProcessingException {
        User user = new User();
        user.setName("Jack sparrow");

        Optional<User> user1 = lookupService.get(new LookupKey("CORP_USER", "jack_user"), User.class);
        Assertions.assertFalse(user1.isPresent());
    }

    @Test
    void testSaveMap() throws LookupJsonProcessingException, LookUpWriteFailedException {
        Map<String, String> kvMap = new HashMap<>();
        kvMap.put("Christopher Nolan", "Interstellar");
        kvMap.put("Steven Spielberg", "Schindler's List");
        kvMap.put("Martin Scorsese", "Goodfellas");

        LookupKey lookupKey = new LookupKey(MOVIE_NAMESPACE, "director-move-map");

        lookupService.save(lookupKey, kvMap);

        Optional<Map<String, String>> optionalMap = lookupService.get(lookupKey, new TypeReference<Map<String, String>>(){});
        Assertions.assertTrue(optionalMap.isPresent());
        Assertions.assertEquals(kvMap, optionalMap.get());
    }

}
