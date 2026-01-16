package com.company.search.controller;

import com.company.search.model.DocumentEntity;
import com.company.search.service.DocumentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/documents")
public class DocumentController {
    private final DocumentService s;

    public DocumentController(DocumentService s) {
        this.s = s;
    }

    @PostMapping
    public DocumentEntity create(@RequestBody DocumentEntity d) {
        return s.save(d);
    }

    @GetMapping("/{id}")
    public DocumentEntity get(@PathVariable String id) {
        return s.get(id);
    }

    @GetMapping("/search")
    public Iterable<DocumentEntity> search(@RequestParam String q) {
        return s.search();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        s.delete(id);
    }
}