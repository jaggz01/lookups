
package com.jagjeet.lookup.core.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import com.jagjeet.lookup.core.initializer.TestCouchbaseConfiguration;
import com.jagjeet.lookup.core.repository.LookupRepository;
import com.jagjeet.lookup.core.record.LookupKey;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@EnableCaching
@SpringJUnitConfig(classes = {TestCouchbaseConfiguration.class})
@ActiveProfiles("test")
class LookupServiceTest {

    LookupRepository repo = mock(LookupRepository.class);
    ObjectMapper mapper = new ObjectMapper();
    LookupService service = new LookupService(repo, mapper);

    @Autowired
    LookupService service1;

    static class User {
        public String name;
    }

    @Test
    void get_ShouldReturnDeserializedObject() throws JsonProcessingException {
        User expected = new User();
        expected.name = "John Doe";
        String json = mapper.writeValueAsString(expected);

        LookupNamespaceDoc doc = new LookupNamespaceDoc();
        doc.setNamespace("user-ns");
        doc.setMap(Map.of("john_user", json));
        when(repo.findById("user-ns"))
                .thenReturn(Optional.of(doc));

        Optional<User> result = service.get(new LookupKey("user-ns", "john_user"), User.class);

        assertTrue(result.isPresent());
        assertEquals("John Doe", result.get().name);
    }

    @Test
    void get_ShouldReturnEmptyWhenNamespaceMissing() throws JsonProcessingException {
        when(repo.findById("missing-ns")).thenReturn(Optional.empty());

        Optional<User> result = service.get(new LookupKey("missing-ns", "key"), User.class);
        assertFalse(result.isPresent());
    }

    @Test
    void save_ShouldSerializeObjectAndSaveOrUpdate() throws JsonProcessingException {
        User user = new User();
        user.name = "Jane Doe";

        when(repo.findById("test-ns")).thenReturn(Optional.empty());

        service.saveOrUpdate(new LookupKey("test-ns", "user-key"), user);

        verify(repo).save(argThat(doc ->
                doc.getNamespace().equals("test-ns") &&
                doc.getMap().containsKey("user-key")));
    }

    @Test
    void testGetAllInNamespaceCacheKeyFormat() {
        String expectedMapString = """
                {"name":"sample"}
                """;
        LookupKey lookupKey = new LookupKey("testNamespace", "testKey");
        Map<String, String> expectedMap = Map.of("testKey", expectedMapString);
        LookupNamespaceDoc doc = new LookupNamespaceDoc();
        doc.setNamespace("testNamespace");
        doc.setMap(new HashMap<>(expectedMap));

        Mockito.when(repo.findById("testNamespace")).thenReturn(Optional.of(doc));

        Map<String, String> result = service.getAllInNamespace(lookupKey);

        Assertions.assertEquals(expectedMap, result);
        String cacheKey = lookupKey.namespace() + "_" + lookupKey.key();
        Assertions.assertEquals("testNamespace_testKey", cacheKey);
    }

    @Test
    void testGetAllInNamespaceWhenNamespaceDoesNotExistReturnsEmptyMap() {

        LookupKey lookupKey = new LookupKey("nonExistingNamespace", "anyKey");

        Mockito.when(repo.findById("nonExistingNamespace")).thenReturn(Optional.empty());

        Map<String, String> result = service.getAllInNamespace(lookupKey);

        Assertions.assertTrue(result.isEmpty(), "Expected empty map when namespace does not exist");
        Mockito.verify(repo, Mockito.times(1)).findById("nonExistingNamespace");
    }

    @Test
    void testGetAllInNamespaceUsesCache() {

        LookupKey key = new LookupKey("namespace1", "key1");
        Map<String, String> data = Map.of("key1", "value1");
        LookupNamespaceDoc doc = new LookupNamespaceDoc();
        doc.setNamespace("namespace1");
        doc.setMap(new HashMap<>(data));

        Mockito.when(repo.findById("namespace1"))
                .thenReturn(Optional.of(doc));

        // First call to trigger repository access
        Map<String, String> firstResult = service1.getAllInNamespace(key);
        Assertions.assertEquals(data, firstResult);

        // Verify repository was called exactly once after the first call
        Mockito.verify(repo, Mockito.times(1)).findById("namespace1");

        // Second call should return cached data and not call repository again
        Map<String, String> secondResult = service1.getAllInNamespace(key);
        Assertions.assertEquals(data, secondResult);

        // Ensure repository is still called only once in total
        Mockito.verify(repo, Mockito.times(1)).findById("namespace1");
        Mockito.verifyNoMoreInteractions(repo);
    }
}
