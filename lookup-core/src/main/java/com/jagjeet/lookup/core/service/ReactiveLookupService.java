package com.jagjeet.lookup.core.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import com.jagjeet.lookup.core.record.LookupKey;
import com.jagjeet.lookup.core.repository.ReactiveLookupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import reactor.core.publisher.Mono;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.*;

@RequiredArgsConstructor
public class ReactiveLookupService {

    private final ReactiveLookupRepository lookupRepository;
    private final ObjectMapper objectMapper;

    @Cacheable(cacheNames = "lookupCache", key = "#lookupKey.namespace() + '_' + #lookupKey.key()")
    public <T> Mono<T> get(LookupKey lookupKey, Class<T> valueType) {
        return getAllInNamespace(lookupKey)
                .flatMap(map -> {
                        if(map.isEmpty())    return Mono.empty();
                        if(Objects.isNull(map.get(lookupKey.key()))) return Mono.empty();
                        if(map.get(lookupKey.key()) instanceof  String) return Mono.just((T)map.get(lookupKey.key()));
                    return Mono.fromCallable(() -> objectMapper.readValue(map.get(lookupKey.key()), valueType));
                })
                .switchIfEmpty(Mono.empty());

    }
    @Cacheable(cacheNames = "lookupCache", key = "#lookupKey.namespace() + '_' + #lookupKey.key()")
    public <T> Mono<T> get(LookupKey lookupKey, TypeReference<T> type) {

        return getAllInNamespace(lookupKey)
                .flatMap(map -> {
                    if(map.isEmpty())    return Mono.empty();
                    if(Objects.isNull(map.get(lookupKey.key()))) return Mono.empty();
                    if(map.get(lookupKey.key()) instanceof  String) return Mono.just((T)map.get(lookupKey.key()));
                    return Mono.fromCallable(() -> objectMapper.readValue(map.get(lookupKey.key()), type));
                })
                .switchIfEmpty(Mono.empty());
    }

    public void deleteAllNamespaces() {
        lookupRepository.deleteAll();
    }

    public void deleteNamespace(LookupKey lookupKey) {
        lookupRepository.deleteById(lookupKey.namespace());
    }

    public Mono<Boolean> existsNameSpace(LookupKey lookupKey) {
        return lookupRepository.existsById(lookupKey.namespace());
    }

    @Cacheable(cacheNames = "lookupCache", key = "#lookupKey.namespace()")
    public Mono<Map<String, String>>  getAllInNamespace(LookupKey lookupKey) {
        return lookupRepository.findById(lookupKey.namespace())
                .flatMap(lookupNamespaceDoc -> Mono.just(lookupNamespaceDoc.getMap()))
                .defaultIfEmpty(Collections.emptyMap());
    }

    public <T> void saveOrUpdate(LookupKey lookupKey, T value) {
        String rawJson = (value instanceof  String)? (String)value : objectMapper.writeValueAsString(value);

        lookupRepository.findById(lookupKey.namespace())
                .switchIfEmpty(createLookupNamespaceDoc(lookupKey))
                .flatMap(lookupNamespaceDoc -> {
                    lookupNamespaceDoc.getMap().put(lookupKey.key(), rawJson);
                    return Mono.just(lookupNamespaceDoc);
                })
                .doOnNext(lookupRepository::save).then();
    }

    private Mono<LookupNamespaceDoc> createLookupNamespaceDoc(LookupKey lookupKey) {
        LookupNamespaceDoc d = new LookupNamespaceDoc();
        d.setNamespace(lookupKey.namespace());
        d.setMap(new HashMap<>());
        return Mono.just(d);
    }
}
