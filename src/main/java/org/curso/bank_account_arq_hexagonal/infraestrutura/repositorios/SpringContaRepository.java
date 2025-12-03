package org.curso.bank_account_arq_hexagonal.infraestrutura.repositorios;

import org.curso.bank_account_arq_hexagonal.infraestrutura.entidades.ContaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface SpringContaRepository extends JpaRepository<ContaEntity, UUID> {
    Optional<ContaEntity> findByNumero(String numero);
}