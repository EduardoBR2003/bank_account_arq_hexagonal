package org.curso.bank_account_arq_hexagonal.dominio.portas.entrada;

import org.curso.bank_account_arq_hexagonal.dominio.Conta;

import java.math.BigDecimal;

public interface ContaServicePort {
    Conta criarConta(Conta conta);
    Conta buscarPorNumero(String numero);
    void realizarSaque(String numero, BigDecimal valor);
}