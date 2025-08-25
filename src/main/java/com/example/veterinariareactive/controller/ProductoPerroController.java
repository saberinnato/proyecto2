package com.example.veterinariareactive.controller;


import com.example.veterinariareactive.domain.ProductoPerro;
import com.example.veterinariareactive.dto.ProductoPerroRequest;
import com.example.veterinariareactive.service.ProductoPerroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/veterinaria/productos-perros")
public class ProductoPerroController {

    private final ProductoPerroService service;

    public ProductoPerroController(ProductoPerroService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<ProductoPerro> listar(@RequestParam(value = "q", required = false) String q) {
        return service.listar(q);
    }

    @GetMapping("/{id}")
    public Mono<ProductoPerro> obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ProductoPerro> crear(@Valid @RequestBody ProductoPerroRequest req) {
        return service.crear(req);
    }

    @PutMapping("/{id}")
    public Mono<ProductoPerro> actualizar(@PathVariable Long id, @Valid @RequestBody ProductoPerroRequest req) {
        return service.actualizar(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> eliminar(@PathVariable Long id) {
        return service.eliminar(id);
    }
}