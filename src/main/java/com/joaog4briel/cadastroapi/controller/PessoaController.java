package com.joaog4briel.cadastroapi.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.joaog4briel.cadastroapi.model.Pessoa;
import com.joaog4briel.cadastroapi.repository.PessoaRepository;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    private PessoaRepository repository;

    public PessoaController(PessoaRepository repository) {
        this.repository = repository;
    }

    // POST /pessoas → cadastra pessoa já com endereço
    @PostMapping
    public Pessoa criar(@RequestBody Pessoa pessoa) {
        return repository.save(pessoa);
    }

    // GET /pessoas → lista todas
    @GetMapping
    public List<Pessoa> listar() {
        return repository.findAll();
    }

    // GET /pessoas/1 → retorna pessoa com id, dados e endereço
    @GetMapping("/{id}")
    public Pessoa buscar(@PathVariable Long id) {
        return repository.findById(id).get();
    }
}
