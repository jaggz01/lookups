package com.jagjeet.lookup.core.repository;

import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import org.springframework.data.couchbase.repository.ReactiveCouchbaseRepository;

public interface ReactiveLookupRepository  extends ReactiveCouchbaseRepository<LookupNamespaceDoc, String> {
}
