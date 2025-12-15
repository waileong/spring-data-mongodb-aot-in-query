package org.example.springdatamongodb.aot.in.query.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Set;

@Document
public class Testing {
    @Id
    private String id;
    private Set<String> testSet;

    public Testing() {
    }

    public Testing(Set<String> testSet) {
        this.testSet = testSet;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Set<String> getTestSet() {
        return testSet;
    }

    public void setTestSet(Set<String> testSet) {
        this.testSet = testSet;
    }
}