package org.example.springdatamongodb.aot.in.query;

import org.example.springdatamongodb.aot.in.query.repository.TestingRepository;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@AutoConfiguration
@EnableMongoRepositories(basePackageClasses = TestingRepository.class)
public class RepositoriesAutoConfiguration {
}