package com.test_docker_101.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/testdb")
@CrossOrigin(origins = "*")
public class TestDatabaseController {

    @Autowired
    private TestDatabaseRepository repository;

    @GetMapping
    public List<TestDatabase> getAll() {
        return repository.findAll();
    }
}
