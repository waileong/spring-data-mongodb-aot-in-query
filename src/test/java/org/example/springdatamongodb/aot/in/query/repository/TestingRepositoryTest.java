package org.example.springdatamongodb.aot.in.query.repository;

import org.example.springdatamongodb.aot.in.query.RepositoriesAutoConfiguration;
import org.example.springdatamongodb.aot.in.query.model.Testing;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@DataMongoTest
@ImportAutoConfiguration(RepositoriesAutoConfiguration.class)
@ActiveProfiles("test")
class TestingRepositoryTest {

    @Autowired
    private TestingRepository testingRepository;

    @BeforeEach
    void setUp() {
        testingRepository.deleteAll();
    }

    @Test
    void testFindByTestSetContains() {
        this.testingRepository.save(new Testing(Set.of("A", "B", "C")));

        List<Testing> a = testingRepository.findByTestSetContains("A");
        assertThat(a).hasSize(1);
    }

    @Test
    void testCountByTestSetContains() {
        this.testingRepository.save(new Testing(Set.of("A", "B", "C")));

        long count = testingRepository.countByTestSetContains("A");
        assertThat(count).isEqualTo(1);
    }

    @Test
    void testFindByTestSetIn() {
        this.testingRepository.save(new Testing(Set.of("A", "B", "C")));

        List<Testing> a = testingRepository.findByTestSetIn("A");
        assertThat(a).hasSize(1);
    }

    @Test
    void testCountByTestSetIn() {
        this.testingRepository.save(new Testing(Set.of("A", "B", "C")));

        long count = testingRepository.countByTestSetIn("A");
        assertThat(count).isEqualTo(1);
    }
}