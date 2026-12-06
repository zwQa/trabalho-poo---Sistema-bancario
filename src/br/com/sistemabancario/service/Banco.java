package br.com.sistemabancario.service;

import java.util.List;
import java.util.ArrayList;

import br.com.sistemabancario.model.ContaBancaria;
import br.com.sistemabancario.model.Cliente;


public class Banco {

        private static Banco instance;
        private final List<ContaBancaria> contas;
        private final List<Cliente> clientes;
    

        private Banco() {
            contas = new ArrayList<>();
            clientes = new ArrayList<>();
        }

        public static Banco getInstance() {
            if (instance == null) {
                instance = new Banco();
            }
            return instance;
        }

        public List<ContaBancaria> getContas() {
            return List.copyOf(contas);
        }

        public List<Cliente> getClientes() {
            return List.copyOf(clientes);
        }

        public Cliente buscarCliente(String cpf) {
            if (cpf == null || cpf.trim().isEmpty()) {
                throw new IllegalArgumentException("CPF não pode ser nulo ou vazio");
            }
            for (Cliente cliente : clientes) {
                if (cpf.equals(cliente.getCpf())) {
                    return cliente;
                }
            }
            return null;
        }

        public void cadastrarCliente(Cliente cliente) {
            if (cliente == null) {
                throw new IllegalArgumentException("Cliente não pode ser nulo");
            }
            if (buscarCliente(cliente.getCpf()) != null) {
                throw new IllegalArgumentException("Cliente com CPF " + cliente.getCpf() + " já cadastrado");
            }
            clientes.add(cliente);
        }

        public ContaBancaria buscarConta(String numeroConta) {
            if (numeroConta == null || numeroConta.trim().isEmpty()) {
                throw new IllegalArgumentException("Número da conta não pode ser nulo ou vazio");
            }
            for (ContaBancaria conta : contas) {
                if (numeroConta.equals(conta.getNumeroConta())) {
                    return conta;
                }
            }
            return null;
        }

        public void cadastrarConta(ContaBancaria conta) {
            if (conta == null) {
                throw new IllegalArgumentException("Conta não pode ser nula");
            }
            if (buscarConta(conta.getNumeroConta()) != null) {
                throw new IllegalArgumentException("Conta com número " + conta.getNumeroConta() + " já cadastrada");
            }
            Cliente titularCadastrado = buscarCliente(conta.getTitular().getCpf());
            if (titularCadastrado != conta.getTitular()) {
                throw new IllegalArgumentException("Titular da conta não está cadastrado no banco");
            }
            contas.add(conta);
        }


}
