package com.jagjeet.lookup.core.repository;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jagjeet.lookup.core.domain.LookupEntry;
import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import com.jagjeet.lookup.core.initializer.CouchbaseTestContainerBase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import java.util.HashMap;
import java.util.Map;

@SpringJUnitConfig
@ContextConfiguration
public class LookupRepositoryTest extends CouchbaseTestContainerBase {

    static LookupRepository lookupRepository;

    static ObjectMapper objectMapper = new ObjectMapper();

    @BeforeAll
    static void saveMockData() throws JsonProcessingException {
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
    void testCouchbaseGetOperation() throws JsonProcessingException {
        JsonNode jsonNode = objectMapper.readTree("{\"name\":\"John Doe\"}");
        Assertions.assertEquals(lookupRepository.findByNamespaceAndKey("user-namespace", "users"), jsonNode);
    }
}
