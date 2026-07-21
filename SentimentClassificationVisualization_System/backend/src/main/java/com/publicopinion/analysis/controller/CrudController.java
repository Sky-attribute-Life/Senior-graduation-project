package com.publicopinion.analysis.controller;

import com.publicopinion.analysis.dto.ApiResponse;
import com.publicopinion.analysis.service.CrudService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

public abstract class CrudController<T> {
    private final CrudService<T> service;

    protected CrudController(CrudService<T> service) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<T>> list() {
        return ApiResponse.ok(service.list());
    }

    @GetMapping("/{id}")
    public ApiResponse<T> get(@PathVariable Long id) {
        return ApiResponse.ok(service.get(id));
    }

    @PostMapping
    public ApiResponse<T> create(@RequestBody T entity) {
        return ApiResponse.ok(service.save(entity));
    }

    @PutMapping("/{id}")
    public ApiResponse<T> update(@PathVariable Long id, @RequestBody T entity) {
        service.get(id);
        return ApiResponse.ok(service.save(entity));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ApiResponse.ok(null);
    }
}
