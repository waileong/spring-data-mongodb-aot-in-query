package org.example.springdatamongodb.aot.in.query.repository;

import org.example.springdatamongodb.aot.in.query.model.Testing;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface TestingRepository extends CrudRepository<Testing, String> {

    // the `contains` is expecting a Set
    List<Testing> findByTestSetContains(Set<String> testSet);

    // but non-collection, single value is also valid in non-AOT mode
    List<Testing> findByTestSetContains(String string);

    // the `in` is expecting a Collection
    List<Testing> findByTestSetIn(Set<String> stringSet);

    // but non-collection, single value is also valid in non-AOT mode
    List<Testing> findByTestSetIn(String string);

    // valid in non-AOT mode
    long countByTestSetContains(String string);

    // valid in non-AOT mode
    long countByTestSetIn(String string);
}