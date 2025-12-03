package org.curso.bank_account_arq_hexagonal.dominio.servicos;


import org.curso.bank_account_arq_hexagonal.dominio.Conta;
import org.curso.bank_account_arq_hexagonal.dominio.portas.entrada.ContaServicePort;
import org.curso.bank_account_arq_hexagonal.dominio.portas.saida.ContaRepositoryPort;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Transactional
public class ContaServiceImp implements ContaServicePort {

    private final ContaRepositoryPort contaRepository;

    public ContaServiceImp(ContaRepositoryPort contaRepository) {
        this.contaRepository = contaRepository;
    }

    @Override
    public Conta criarConta(Conta conta) {
        return contaRepository.salvar(conta);
    }

    @Override
    public Conta buscarPorNumero(String numero) {
        return contaRepository.buscarPorNumero(numero)
                .orElseThrow(() -> new RuntimeException("Conta não encontrada"));
    }

    @Override
    public void realizarSaque(String numero, BigDecimal valor) {
        var conta = buscarPorNumero(numero);
        conta.sacar(valor); // Regra de negócio no domínio
        contaRepository.salvar(conta); // Persistência
    }
}