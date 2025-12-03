package org.curso.bank_account_arq_hexagonal.infraestrutura.configuracao;

import org.curso.bank_account_arq_hexagonal.dominio.portas.entrada.ContaServicePort;
import org.curso.bank_account_arq_hexagonal.dominio.portas.saida.ContaRepositoryPort;
import org.curso.bank_account_arq_hexagonal.dominio.servicos.ContaServiceImp;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Configuracao {

    @Bean
    public ContaServicePort contaService(ContaRepositoryPort contaRepositoryPort) {
        return new ContaServiceImp(contaRepositoryPort);
    }
}