package com.jagjeet.lookup.core.api;

import com.jagjeet.lookup.core.record.LookupKey;
import reactor.core.publisher.Mono;
import tools.jackson.core.type.TypeReference;

import java.util.Map;

public interface ReactiveLookupAPI {

    Mono<Map<String, String>> getAllInNamespace(LookupKey lookupKey);

    <T> Mono<T> get(LookupKey lookupKey, TypeReference<T> typeReference);

    <T> Mono<T> get(LookupKey lookupKey, Class<T> valueType);

    <T> Mono<Void> saveOrUpdate(LookupKey lookupKey, T value);
}
