package com.jagjeet.lookup.core.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jagjeet.lookup.core.domain.LookupEntry;
import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import com.jagjeet.lookup.core.domain.record.LookupKey;
import com.jagjeet.lookup.core.repository.LookupRepository;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

@RequiredArgsConstructor
public class LookupService {

    private final LookupRepository lookupRepository;
    private final ObjectMapper objectMapper;

    public <T> Optional<T> get(LookupKey lookupKey, Class<T> valueType) {

        Map<String, Object> lookupNameSpaceKV = getAllInNamespace(lookupKey);

        if(lookupNameSpaceKV.isEmpty()) return Optional.empty();

        Object unTyped = lookupNameSpaceKV.get(lookupKey.key());

        if(Objects.isNull(unTyped)) return Optional.empty();

        return Optional.of(objectMapper.convertValue(unTyped, valueType));
    }

    public Map<String, Object>  getAllInNamespace(LookupKey lookupKey) {
        HashMap<String, Object> emptyMap =  new HashMap<>();
        return lookupRepository.findById(lookupKey.namespace())
                .map(lookupNamespaceDoc -> new HashMap<>(lookupNamespaceDoc.getMap()))
                .orElse(emptyMap);
    }

    public <T> void save(LookupKey lookupKey, T value) {
        LookupNamespaceDoc doc =
                lookupRepository
                        .findById(lookupKey.namespace())
                        .orElseGet(() -> {
                            LookupNamespaceDoc d = new LookupNamespaceDoc();
                            d.setNamespace(lookupKey.namespace());
                            d.setMap(new HashMap<>());
                            return d;
                        });
        doc.getMap().put(lookupKey.key(), value);

        lookupRepository.save(doc);
    }

}
