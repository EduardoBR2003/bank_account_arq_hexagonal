package org.curso.bank_account_arq_hexagonal.infraestrutura.adaptadores;

import org.curso.bank_account_arq_hexagonal.dominio.Conta;
import org.curso.bank_account_arq_hexagonal.dominio.portas.saida.ContaRepositoryPort;
import org.curso.bank_account_arq_hexagonal.infraestrutura.entidades.ContaEntity;
import org.curso.bank_account_arq_hexagonal.infraestrutura.repositorios.SpringContaRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ContaRepositoryAdapter implements ContaRepositoryPort {

    private final SpringContaRepository springRepository;

    public ContaRepositoryAdapter(SpringContaRepository springRepository) {
        this.springRepository = springRepository;
    }

    @Override
    public Conta salvar(Conta conta) {
        ContaEntity entity = new ContaEntity(conta);
        return springRepository.save(entity).toConta();
    }

    @Override
    public Optional<Conta> buscarPorNumero(String numero) {
        return springRepository.findByNumero(numero)
                .map(ContaEntity::toConta);
    }
}