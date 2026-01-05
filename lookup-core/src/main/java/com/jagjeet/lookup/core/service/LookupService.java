package com.jagjeet.lookup.core.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import com.jagjeet.lookup.core.record.LookupKey;
import com.jagjeet.lookup.core.repository.LookupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

@RequiredArgsConstructor
public class LookupService {

    private final LookupRepository lookupRepository;
    private final ObjectMapper objectMapper;

    @Cacheable(cacheNames = "lookupCache", key = "#lookupKey.namespace() + '_' + #lookupKey.key()")
    public <T> Optional<T> get(LookupKey lookupKey, Class<T> valueType) throws JsonProcessingException {

        Map<String, String> lookupNameSpaceKV = getAllInNamespace(lookupKey);

        if(lookupNameSpaceKV.isEmpty()) return Optional.empty();

        String unTyped = lookupNameSpaceKV.get(lookupKey.key());

        if(Objects.isNull(unTyped)) return Optional.empty();

        return Optional.of(objectMapper.readValue(unTyped, valueType));
    }

    @Cacheable(cacheNames = "lookupCache", key = "#lookupKey.namespace() + '_' + #lookupKey.key()")
    public <T> Optional<T> get(LookupKey lookupKey, TypeReference<T> type) throws JsonProcessingException {

        Map<String, String> lookupNameSpaceKV = getAllInNamespace(lookupKey);

        if(lookupNameSpaceKV.isEmpty()) return Optional.empty();

        String unTyped = lookupNameSpaceKV.get(lookupKey.key());

        if(Objects.isNull(unTyped)) return Optional.empty();

        return Optional.of(objectMapper.readValue(unTyped, type));
    }

    public void deleteAllNamespaces() {
        lookupRepository.deleteAll();
    }

    public void deleteNamespace(LookupKey lookupKey) {
        lookupRepository.deleteById(lookupKey.namespace());
    }

    public boolean existsNameSpace(LookupKey lookupKey) {
        return lookupRepository.existsById(lookupKey.namespace());
    }

    @Cacheable(cacheNames = "lookupCache", key = "#lookupKey.namespace() + '_' + #lookupKey.key()")
    public Map<String, String>  getAllInNamespace(LookupKey lookupKey) {
        HashMap<String, String> emptyMap =  new HashMap<>();
        return lookupRepository.findById(lookupKey.namespace())
                .map(lookupNamespaceDoc -> new HashMap<>(lookupNamespaceDoc.getMap()))
                .orElse(emptyMap);
    }

    public <T> void saveOrUpdate(LookupKey lookupKey, T value) throws JsonProcessingException {
        String rawJson = objectMapper.writeValueAsString(value);
        LookupNamespaceDoc doc =
                lookupRepository
                        .findById(lookupKey.namespace())
                        .orElseGet(() -> {
                            LookupNamespaceDoc d = new LookupNamespaceDoc();
                            d.setNamespace(lookupKey.namespace());
                            d.setMap(new HashMap<>());
                            return d;
                        });
        doc.getMap().put(lookupKey.key(), rawJson);

        lookupRepository.save(doc);
    }
}
