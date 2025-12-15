package org.example.springdatamongodb.aot.in.query.repository;

import org.example.springdatamongodb.aot.in.query.model.Testing;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Set;

@Repository
public interface TestingRepository extends CrudRepository<Testing, String> {

    List<Testing> findByTestSetContains(String string);

    List<Testing> findByTestSetIn(String string);

    long countByTestSetContains(String string);

    long countByTestSetIn(String string);
}