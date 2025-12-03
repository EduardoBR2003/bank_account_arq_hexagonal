package org.curso.bank_account_arq_hexagonal.aplicacao.controllers;


import org.curso.bank_account_arq_hexagonal.aplicacao.dtos.SaqueDTO;
import org.curso.bank_account_arq_hexagonal.dominio.Conta;
import org.curso.bank_account_arq_hexagonal.dominio.portas.entrada.ContaServicePort;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@RestController
@RequestMapping("/contas")
public class ContaController {

    private final ContaServicePort contaServicePort;

    // O Spring vai injetar o Bean configurado (veja abaixo)
    public ContaController(ContaServicePort contaServicePort) {
        this.contaServicePort = contaServicePort;
    }

    @PostMapping
    public Conta criar(@RequestBody Conta conta) {
        return contaServicePort.criarConta(conta);
    }

    @GetMapping("/{numero}")
    public Conta buscar(@PathVariable String numero) {
        return contaServicePort.buscarPorNumero(numero);
    }

    @PostMapping("/{numero}/saque")
    public void sacar(@PathVariable String numero, @RequestBody SaqueDTO saqueDTO) {
        contaServicePort.realizarSaque(numero, saqueDTO.valor);
    }
}