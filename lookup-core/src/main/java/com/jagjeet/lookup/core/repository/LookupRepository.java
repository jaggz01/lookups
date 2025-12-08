package com.jagjeet.lookup.core.repository;

import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import org.springframework.data.couchbase.repository.CouchbaseRepository;

import java.util.List;
import java.util.Optional;

public interface LookupRepository extends CouchbaseRepository<LookupNamespaceDoc, String> {

    <LookupNamespaceDoc> Optional<List<LookupNamespaceDoc>> findByNamespace(String namespace);

    <LookupEntry> Optional<LookupEntry> findByNamespaceAndKey(String namespace, String key);

}
