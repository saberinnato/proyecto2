package com.example.veterinariareactive.repository;

import com.example.veterinariareactive.domain.ProductoPerro;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface ProductoPerroRepository extends ReactiveCrudRepository<ProductoPerro, Long> {
    Flux<ProductoPerro> findByNombreContainingIgnoreCase(String nombre);
}