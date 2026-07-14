package com.test_docker_101.demo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TestDatabaseRepository extends JpaRepository<TestDatabase, Long> {
}
