package com.joaog4briel.cadastroapi.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.joaog4briel.cadastroapi.model.Pessoa;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
}
