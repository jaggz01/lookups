package com.jagjeet.lookup.core.api;

import com.jagjeet.lookup.core.record.LookupKey;
import com.jagjeet.lookup.core.service.ReactiveLookupService;
import lombok.RequiredArgsConstructor;
import org.springframework.util.Assert;
import reactor.core.publisher.Mono;
import tools.jackson.core.type.TypeReference;

import java.util.Map;

@RequiredArgsConstructor
public class ReactiveDefaultLookupAPI implements  ReactiveLookupAPI{

    private final ReactiveLookupService reactiveLookupService;

    @Override
    public Mono<Map<String, String>> getAllInNamespace(LookupKey lookupKey) {
        lookupKeyValidations(lookupKey);
        return reactiveLookupService.getAllInNamespace(lookupKey);
    }

    @Override
    public <T> Mono<T> get(LookupKey lookupKey, TypeReference<T> typeReference) {
        lookupKeyValidations(lookupKey);
        return reactiveLookupService.get(lookupKey, typeReference);
    }

    @Override
    public <T> Mono<T> get(LookupKey lookupKey, Class<T> valueType)  {
        lookupKeyValidations(lookupKey);
        return reactiveLookupService.get(lookupKey, valueType);
    }

    @Override
    public <T> Mono<Void> saveOrUpdate(LookupKey lookupKey, T value) {
        lookupKeyValidations(lookupKey);
        return reactiveLookupService.saveOrUpdate(lookupKey, value);
    }

    public void lookupKeyValidations(LookupKey lookupKey) {
        Assert.notNull(lookupKey, "LookupKey cannot be null");
        Assert.notNull(lookupKey.namespace(), "Namespace in lookup-key cannot be null for this operation");
    }
}
