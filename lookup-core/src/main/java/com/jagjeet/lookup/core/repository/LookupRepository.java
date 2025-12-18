package com.jagjeet.lookup.core.repository;

import com.jagjeet.lookup.core.domain.LookupNamespaceDoc;
import org.springframework.data.repository.CrudRepository;

public interface LookupRepository extends CrudRepository<LookupNamespaceDoc, String> {

}
