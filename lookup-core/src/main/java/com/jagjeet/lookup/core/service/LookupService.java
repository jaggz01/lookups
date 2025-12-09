package com.jagjeet.lookup.core.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jagjeet.lookup.core.domain.LookupEntry;
import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import com.jagjeet.lookup.core.domain.record.LookupKey;
import com.jagjeet.lookup.core.repository.LookupRepository;
import lombok.RequiredArgsConstructor;

import javax.swing.text.html.Option;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
public class LookupService {

    private final LookupRepository lookupRepository;
    private final ObjectMapper objectMapper;

    public <T> Optional<T> get(LookupKey lookupKey, Class<T> valueType) {
        Optional<LookupEntry> lookupEntry =  lookupRepository.findById(lookupKey.namespace())
                .map(lookupNamespaceDoc -> lookupNamespaceDoc.getValue().get(lookupKey.key()));
        if(!lookupEntry.isEmpty()) {
            return Optional.of(objectMapper.convertValue(lookupEntry.get().getJsonNode(), valueType));
        }

        return Optional.empty();
    }

    public Map<String, LookupEntry>  getAllInNamespace(LookupKey lookupKey) {
        return lookupRepository.findById(lookupKey.namespace())
                .map(LookupNamespaceDoc::getValue)
                .orElse(Collections.emptyMap());
    }

    public <T> void save(LookupKey lookupKey, T value) {
        LookupEntry lookupEntry = new LookupEntry();
        lookupEntry.setJsonNode(objectMapper.valueToTree(value));
        lookupEntry.setVersion(1l);

        LookupNamespaceDoc lookupNamespaceDoc = new LookupNamespaceDoc();
        lookupNamespaceDoc.setNamespace(lookupKey.namespace());
        Map<String, LookupEntry> map = getAllInNamespace(lookupKey);
        if(map != null)
            map.put(lookupKey.key(), lookupEntry);
        else {
            map = new HashMap<>();
            map.put(lookupKey.key(), lookupEntry);
        }
        lookupRepository.save(lookupNamespaceDoc);
    }
}
