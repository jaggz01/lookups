package com.jagjeet.lookup.core.repository;

import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import org.springframework.data.couchbase.repository.CouchbaseRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

public interface LookupRepository extends CrudRepository<LookupNamespaceDoc, String> {

}
