package com.jagjeet.lookup.core.service;

import com.jagjeet.lookup.core.domain.LookupEntry;
import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import com.jagjeet.lookup.core.domain.record.LookupKey;
import com.jagjeet.lookup.core.repository.LookupRepository;
import lombok.RequiredArgsConstructor;

import java.util.Collections;
import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
public class LookupService {

    private final LookupRepository lookupRepository;

    public Optional<LookupEntry> get(LookupKey lookupKey) {
        return lookupRepository.findById(lookupKey.namespace())
                .map(lookupNamespaceDoc -> lookupNamespaceDoc.getValue().get(lookupKey.key()));
    }

    public Map<String, LookupEntry>  getAllInNamespace(LookupKey lookupKey) {
        return lookupRepository.findById(lookupKey.namespace())
                .map(LookupNamespaceDoc::getValue)
                .orElse(Collections.emptyMap());


    }
}
