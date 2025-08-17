package com.dani.trabalhouninter.repository;

import com.dani.trabalhouninter.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    // posso colocar alguns métodos customizados aqui caso necessário
}