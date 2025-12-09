package com.jagjeet.lookup.core.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jagjeet.lookup.core.domain.LookupEntry;
import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import com.jagjeet.lookup.core.domain.record.LookupKey;
import com.jagjeet.lookup.core.repository.LookupRepository;
import lombok.RequiredArgsConstructor;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
public class LookupService {

    private final LookupRepository lookupRepository;
    private final ObjectMapper objectMapper;

    public <T> Optional<T> get(LookupKey lookupKey, Class<T> valueType) {
        return  lookupRepository.findById(lookupKey.namespace())
                .map(lookupNamespaceDoc -> lookupNamespaceDoc.getMap().get(lookupKey.key()))
                .map(entry -> objectMapper.convertValue(entry.getJsonNode(), valueType));
    }

    public Map<String, LookupEntry>  getAllInNamespace(LookupKey lookupKey) {
        return lookupRepository.findById(lookupKey.namespace())
                .map(LookupNamespaceDoc::getMap)
                .orElse(Collections.emptyMap());
    }

    public <T> void save(LookupKey lookupKey, T value) {
        LookupEntry lookupEntry = new LookupEntry();
        lookupEntry.setJsonNode(objectMapper.valueToTree(value));
        lookupEntry.setVersion(1L);

        LookupNamespaceDoc lookupNamespaceDoc = new LookupNamespaceDoc();
        lookupNamespaceDoc.setNamespace(lookupKey.namespace());
        Map<String, LookupEntry> map = getAllInNamespace(lookupKey);
        if(map != null)
            map.put(lookupKey.key(), lookupEntry);
        else {
            map = new HashMap<>();
            map.put(lookupKey.key(), lookupEntry);
        }
        lookupNamespaceDoc.setMap(map);
        lookupRepository.save(lookupNamespaceDoc);
    }
}
