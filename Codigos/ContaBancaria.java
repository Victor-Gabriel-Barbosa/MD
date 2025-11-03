package com.example.banco.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class ContaBancaria {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String numeroConta;
  private String agencia;
  private String nomeTitular;
  private BigDecimal saldo;

  public ContaBancaria(String numeroConta, String agencia, String nomeTitular, BigDecimal saldo) {
    this.numeroConta = numeroConta;
    this.agencia = agencia;
    this.nomeTitular = nomeTitular;
    this.saldo = saldo;
  }

  public void depositar(BigDecimal valor) {
    if (valor != null && valor.compareTo(BigDecimal.ZERO) > 0) {
      this.saldo = this.saldo.add(valor);
    }
  }

  public void sacar(BigDecimal valor) {
    if (valor != null && valor.compareTo(BigDecimal.ZERO) > 0) {
      this.saldo = this.saldo.subtract(valor);
    }
  }
}