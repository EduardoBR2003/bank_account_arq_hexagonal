package org.curso.bank_account_arq_hexagonal.infraestrutura.entidades;

import org.curso.bank_account_arq_hexagonal.dominio.Conta;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "tb_contas")
public class ContaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", updatable = false, unique = true, nullable = false, columnDefinition = "varchar(36)")
    @Type(type = "org.hibernate.type.UUIDCharType") // Força salvar como Texto, não Binário
    private UUID id;
    private String numero;
    private BigDecimal saldo;

    public ContaEntity() {}

    public ContaEntity(Conta conta) {
        this.id = conta.getId();
        this.numero = conta.getNumero();
        this.saldo = conta.getSaldo();
    }

    public Conta toConta() {
        return new Conta(this.id, this.numero, this.saldo);
    }
}