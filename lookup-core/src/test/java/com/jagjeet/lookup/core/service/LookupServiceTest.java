
package com.jagjeet.lookup.core.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import com.jagjeet.lookup.core.repository.LookupRepository;
import com.jagjeet.lookup.core.record.LookupKey;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LookupServiceTest {

    LookupRepository repo = mock(LookupRepository.class);
    ObjectMapper mapper = new ObjectMapper();
    LookupService service = new LookupService(repo, mapper);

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
}
