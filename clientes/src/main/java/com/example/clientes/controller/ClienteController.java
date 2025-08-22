package com.example.clientes.controller;

import com.example.clientes.repository.ClienteRepository;
import com.example.clientes.model.Cliente;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteRepository repository;

    public ClienteController(ClienteRepository repository) {

        this.repository = repository;
    }

    @GetMapping
    public Flux<Cliente> getAll() {

        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Mono<Cliente> getById(@PathVariable Long id) {

        return repository.findById(id);
    }

    @PostMapping
    public Mono<Cliente> create(@RequestBody Cliente cliente) {

        return repository.save(cliente);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable Long id) {

        return repository.deleteById(id);
    }
}
