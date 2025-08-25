package com.example.veterinariareactive.service;


import com.example.veterinariareactive.domain.ProductoPerro;
import com.example.veterinariareactive.dto.ProductoPerroRequest;
import com.example.veterinariareactive.repository.ProductoPerroRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class ProductoPerroService {

    private final ProductoPerroRepository repo;

    public ProductoPerroService(ProductoPerroRepository repo) {
        this.repo = repo;
    }

    public Flux<ProductoPerro> listar(String q) {
        if (q == null || q.isBlank()) return repo.findAll();
        return repo.findByNombreContainingIgnoreCase(q.trim());
    }

    public Mono<ProductoPerro> obtener(Long id) {
        return repo.findById(id);
    }

    public Mono<ProductoPerro> crear(ProductoPerroRequest req) {
        ProductoPerro p = new ProductoPerro(
                null,
                req.nombre().trim(),
                req.precio(),
                req.stock(),
                null // DB pone CURRENT_TIMESTAMP
        );
        return repo.save(p);
    }

    public Mono<ProductoPerro> actualizar(Long id, ProductoPerroRequest req) {
        return repo.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Producto no encontrado")))
                .flatMap(existing -> {
                    ProductoPerro actualizado = new ProductoPerro(
                            existing.id(),
                            req.nombre().trim(),
                            req.precio(),
                            req.stock(),
                            existing.createdAt() != null ? existing.createdAt() : LocalDateTime.now()
                    );
                    return repo.save(actualizado);
                });
    }

    public Mono<Void> eliminar(Long id) {
        return repo.deleteById(id);
    }
}