package dev.codeio.demoproject.controller;

import org.springframework.web.bind.annotation.*;
import dev.codeio.demoproject.repository.TestRepository;
import dev.codeio.demoproject.model.TestEntity;
import java.util.List;

@RestController
@RequestMapping("/test")
public class TestController {

    private final TestRepository repo;

    public TestController(TestRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<TestEntity> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public TestEntity add(@RequestBody TestEntity entity) {
        return repo.save(entity);
    }
}

