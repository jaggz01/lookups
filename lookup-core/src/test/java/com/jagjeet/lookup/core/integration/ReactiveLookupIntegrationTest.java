package com.jagjeet.lookup.core.integration;

import com.jagjeet.lookup.core.initializer.TestCouchbaseConfiguration;
import com.jagjeet.lookup.core.repository.ReactiveLookupRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = TestCouchbaseConfiguration.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Slf4j
public class ReactiveLookupIntegrationTest {


    @Autowired
    ReactiveLookupRepository lookupRepository;

    @Autowired
    ObjectMapper objectMapper;


}
