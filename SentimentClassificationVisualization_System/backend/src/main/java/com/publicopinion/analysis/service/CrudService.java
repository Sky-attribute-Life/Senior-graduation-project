package com.publicopinion.analysis.service;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public class CrudService<T> {
    private final JpaRepository<T, Long> repository;

    public CrudService(JpaRepository<T, Long> repository) {
        this.repository = repository;
    }

    public List<T> list() {
        return repository.findAll();
    }

    public T get(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Data not found: " + id));
    }

    public T save(T entity) {
        return repository.save(entity);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
