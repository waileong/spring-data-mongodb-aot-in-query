package org.example.springdatamongodb.aot.in.query.repository;

import org.example.springdatamongodb.aot.in.query.RepositoriesAutoConfiguration;
import org.example.springdatamongodb.aot.in.query.model.Testing;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Collection;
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
    void testFindByTestSetContainsSet() {
        this.testingRepository.save(new Testing(Set.of("A", "B", "C")));

        assertThat(testingRepository.findByTestSetContains(Set.of("A")))
                .hasSize(1);
    }

    @Test
    void testFindByTestSetContainsString() {
        this.testingRepository.save(new Testing(Set.of("A", "B", "C")));

        // This is valid in non-AOT mode.
        assertThat(testingRepository.findByTestSetContains("A"))
                .hasSize(1);
    }

    @Test
    void testFindByTestSetInSet() {
        this.testingRepository.save(new Testing(Set.of("A", "B", "C")));

        assertThat(testingRepository.findByTestSetIn(Set.of("A")))
                .hasSize(1);

    }

    @Test
    void testFindByTestSetInString() {
        this.testingRepository.save(new Testing(Set.of("A", "B", "C")));

        // This is valid in non-AOT mode.
        assertThat(testingRepository.findByTestSetIn("A"))
                .hasSize(1);
    }


    @Test
    void testCountByTestSetContains() {
        this.testingRepository.save(new Testing(Set.of("A", "B", "C")));

        // This is valid in non-AOT mode.
        long count = testingRepository.countByTestSetContains("A");
        assertThat(count).isEqualTo(1);
    }


    @Test
    void testCountByTestSetIn() {
        this.testingRepository.save(new Testing(Set.of("A", "B", "C")));

        // This is valid in non-AOT mode.
        long count = testingRepository.countByTestSetIn("A");
        assertThat(count).isEqualTo(1);
    }
}