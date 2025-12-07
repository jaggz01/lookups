package com.jagjeet.lookup.core.repository;

import com.jagjeet.lookup.core.domain.LookupEntry;
import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import org.springframework.data.couchbase.repository.CouchbaseRepository;

import java.util.Optional;

public interface LookupRepository extends CouchbaseRepository<LookupNamespaceDoc, String> {

    Optional<LookupNamespaceDoc> findByNamespace(String namespace);

    Optional<LookupEntry> findByNamespaceAndKey(String namespace, String key);

}
