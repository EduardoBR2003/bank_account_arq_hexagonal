package org.curso.bank_account_arq_hexagonal.dominio.portas.saida;

import org.curso.bank_account_arq_hexagonal.dominio.Conta;

import java.util.Optional;

public interface ContaRepositoryPort {
    Conta salvar(Conta conta);
    Optional<Conta> buscarPorNumero(String numero);
}