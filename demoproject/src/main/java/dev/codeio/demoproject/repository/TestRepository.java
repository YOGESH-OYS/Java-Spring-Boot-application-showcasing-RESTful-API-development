package dev.codeio.demoproject.repository;

//Connectivity and communication with the database

import org.springframework.data.jpa.repository.JpaRepository;
import dev.codeio.demoproject.model.TestEntity;

public interface TestRepository extends JpaRepository<TestEntity, Long> {}

