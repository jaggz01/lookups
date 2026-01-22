package com.jagjeet.lookup.core.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.jagjeet.lookup.core.exception.LookUpWriteFailedException;
import com.jagjeet.lookup.core.exception.LookupJsonProcessingException;
import com.jagjeet.lookup.core.record.LookupKey;
import com.jagjeet.lookup.core.service.LookupService;
import lombok.RequiredArgsConstructor;
import org.springframework.util.Assert;
import tools.jackson.core.type.TypeReference;

import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
public class DefaultLookupAPI implements LookupAPI {

    private final LookupService lookupService;

    public Map<String, String> getAllInNameSpace(LookupKey lookupKey) {
        lookupKeyValidations(lookupKey);
        return lookupService.getAllInNamespace(lookupKey);
    }

    public <T> Optional<T> get(LookupKey lookupKey, TypeReference<T> typeReference) throws LookupJsonProcessingException {
        lookupKeyValidations(lookupKey);
        Assert.notNull(lookupKey.key(), "key cannot be null in lookupkey for this operation");

        try {
            return lookupService.get(lookupKey, typeReference);
        } catch (JsonProcessingException e) {
            throw new LookupJsonProcessingException(e.getMessage(), e);
        }
    }

    public <T> Optional<T> get(LookupKey lookupKey, Class<T> valueType) throws LookupJsonProcessingException {
        lookupKeyValidations(lookupKey);
        Assert.notNull(lookupKey.key(), "key cannot be null in lookupkey for this operation");

        try {
            return lookupService.get(lookupKey, valueType);
        } catch (JsonProcessingException e) {
            throw new LookupJsonProcessingException(e.getMessage(), e);
        }
    }

    @Override
    public <T> void saveOrUpdate(LookupKey lookupKey, T value) throws LookUpWriteFailedException {
        lookupKeyValidations(lookupKey);
        Assert.notNull(lookupKey.key(), "key cannot be null in lookup-key for this operation");
        try {
            lookupService.saveOrUpdate(lookupKey, value);
        } catch (JsonProcessingException jpe) {
            throw new LookUpWriteFailedException(jpe.getMessage(), jpe);
        }
    }

    public void deleteFromNamespace(LookupKey lookupKey) {
        lookupKeyValidations(lookupKey);
        lookupService.deleteNamespace(lookupKey);
    }

    public void deleteAllFromNamespace() {
        lookupService.deleteAllNamespaces();
    }

    public void existNameSpace(LookupKey key) {
        lookupKeyValidations(key);
        lookupService.existsNameSpace(key);
    }

    public void lookupKeyValidations(LookupKey lookupKey) {
        Assert.notNull(lookupKey, "LookupKey cannot be null");
        Assert.notNull(lookupKey.namespace(), "Namespace in lookup-key cannot be null for this operation");
    }

}
