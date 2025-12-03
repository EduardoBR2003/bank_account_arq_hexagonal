package org.curso.bank_account_arq_hexagonal.dominio;

import java.math.BigDecimal;
import java.util.UUID;

public class Conta {
    private UUID id;
    private String numero;
    private BigDecimal saldo;

    public Conta(){

    }

    // Construtores
    public Conta(UUID id, String numero, BigDecimal saldo) {
        this.id = id;
        this.numero = numero;
        this.saldo = saldo;
    }

    public Conta(String numero, BigDecimal saldoInicial) {
        this.numero = numero;
        this.saldo = saldoInicial;
    }

    // Lógica de Negócio Rica
    public void sacar(BigDecimal valor) {
        if (this.saldo.compareTo(valor) < 0) {
            throw new IllegalArgumentException("Saldo insuficiente para o saque.");
        }
        this.saldo = this.saldo.subtract(valor);
    }

    public void depositar(BigDecimal valor) {
        this.saldo = this.saldo.add(valor);
    }

    // Getters
    public UUID getId() { return id; }
    public String getNumero() { return numero; }
    public BigDecimal getSaldo() { return saldo; }
}