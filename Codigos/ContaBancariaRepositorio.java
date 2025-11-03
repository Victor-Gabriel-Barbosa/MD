package com.example.banco.domain.repository;

import com.example.banco.domain.model.ContaBancaria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContaBancariaRepositorio extends JpaRepository<ContaBancaria, Long> {

    /**
     * Busca todas as contas bancárias que possuem saldo negativo.
     * Esta é a implementação destacada conforme solicitado.
     *
     * @return Uma lista de contas com saldo menor que zero.
     */
    @Query("SELECT c FROM ContaBancaria c WHERE c.saldo < 0")
    List<ContaBancaria> buscarContasComSaldoNegativo();

    /**
     * Forma alternativa usando a convenção de nomenclatura de métodos do Spring Data JPA.
     * O Spring Data JPA gera a query automaticamente a partir do nome do método.
     *
     * @return Uma lista de contas com saldo menor que zero.
     */
    List<ContaBancaria> findBySaldoLessThan(BigDecimal valor);
}