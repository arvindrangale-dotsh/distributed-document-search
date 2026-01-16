package com.company.search.service;

import com.company.search.config.TenantContext;
import com.company.search.model.DocumentEntity;
import com.company.search.repository.DocumentRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class DocumentService {
    private final DocumentRepository r;

    public DocumentService(DocumentRepository r) {
        this.r = r;
    }

    public DocumentEntity save(DocumentEntity d) {
        d.setTenantId(TenantContext.get());
        d.setCreatedAt(Instant.now());
        return r.save(d);
    }

    public Iterable<DocumentEntity> search() {
        return r.findAll();
    }

    public DocumentEntity get(String id) {
        return r.findById(id).orElse(null);
    }

    public void delete(String id) {
        r.deleteById(id);
    }
}