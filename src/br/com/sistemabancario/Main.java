
package br.com.sistemabancario;

import java.util.Scanner;
import java.util.List;
import java.time.format.DateTimeFormatter;

import br.com.sistemabancario.service.Banco;
import br.com.sistemabancario.model.Cliente;
import br.com.sistemabancario.model.ClientePremium;
import br.com.sistemabancario.model.ContaBancaria;
import br.com.sistemabancario.model.ContaCorrente;
import br.com.sistemabancario.model.ContaPoupanca;
import br.com.sistemabancario.model.Transacao;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Banco banco = Banco.getInstance();

    private static final DateTimeFormatter formatadorData =
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public static void main(String[] args) {

        int opcao;

        do {
            exibirMenuPrincipal();
            opcao = lerOpcao();

            switch (opcao) {
                case 1 -> menuClientes();
                case 2 -> menuContas();
                case 3 -> menuOperacoes();
                case 4 -> menuGerenciarConta();
                case 0 -> System.out.println("Encerrando sistema...");
                default -> System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenuPrincipal() {

        System.out.println("\n===== SISTEMA BANCARIO =====");
        System.out.println("1 - Clientes");
        System.out.println("2 - Contas");
        System.out.println("3 - Operacoes bancarias");
        System.out.println("4 - Gerenciar conta");
        System.out.println("0 - Sair");
        System.out.print("Selecione uma opcao: ");
    }

    // ==========================================
    // METODOS AUXILIARES
    // ==========================================

    private static int lerOpcao() {

        try {
            return Integer.parseInt(scanner.nextLine().trim());

        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static double lerDouble(String mensagem) {

        System.out.print(mensagem);

        try {
            return Double.parseDouble(
                scanner.nextLine().trim().replace(",", ".")
            );

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Informe um valor numerico valido."
            );
        }
    }

    private static Cliente localizarTitular() {

        System.out.print("Informe o CPF do titular: ");
        String cpf = scanner.nextLine().trim();

        Cliente titular = banco.buscarCliente(cpf);

        if (titular == null) {
            throw new IllegalArgumentException("Cliente nao encontrado.");
        }

        return titular;
    }

    private static ContaBancaria localizarConta() {

        return localizarConta("Informe o numero da conta: ");
    }

    private static ContaBancaria localizarConta(String mensagem) {

        System.out.print(mensagem);
        String numeroConta = scanner.nextLine().trim();

        ContaBancaria conta = banco.buscarConta(numeroConta);

        if (conta == null) {
            throw new IllegalArgumentException("Conta nao encontrada.");
        }

        return conta;
    }

    // ==========================================
    // MENU DE CLIENTES
    // ==========================================

    private static void menuClientes() {

        int opcao;

        do {
            System.out.println("\n===== CLIENTES =====");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Cadastrar cliente Premium");
            System.out.println("3 - Listar clientes");
            System.out.println("4 - Buscar cliente");
            System.out.println("0 - Voltar");
            System.out.print("Selecione uma opcao: ");

            opcao = lerOpcao();

            switch (opcao) {
                case 1 -> cadastrarCliente();
                case 2 -> cadastrarClientePremium();
                case 3 -> listarClientes();
                case 4 -> buscarCliente();
                case 0 -> System.out.println("Retornando ao menu principal...");
                default -> System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private static void cadastrarCliente() {

        System.out.println("\n===== CADASTRO DE CLIENTE =====");

        System.out.print("Nome: ");
        String nome = scanner.nextLine().trim();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine().trim();

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        try {

            Cliente cliente = new Cliente(nome, cpf, email);

            banco.cadastrarCliente(cliente);

            System.out.println("Cliente cadastrado com sucesso!");

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void cadastrarClientePremium() {

        System.out.println("\n===== CADASTRO DE CLIENTE PREMIUM =====");

        System.out.print("Nome: ");
        String nome = scanner.nextLine().trim();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine().trim();

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        try {

            double desconto = lerDouble("Desconto da tarifa (%): ");

            ClientePremium cliente = new ClientePremium(
                nome, cpf, email, desconto
            );

            banco.cadastrarCliente(cliente);

            System.out.println("Cliente Premium cadastrado com sucesso!");

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void exibirCliente(Cliente cliente) {

        System.out.println("Nome: " + cliente.getNome());
        System.out.println("CPF: " + cliente.getCpf());
        System.out.println("Email: " + cliente.getEmail());

        if (cliente instanceof ClientePremium premium) {

            System.out.println("Tipo: Premium");

            System.out.printf(
                "Desconto: %.2f%%%n",
                premium.getDescontoTarifa()
            );

        } else {
            System.out.println("Tipo: Convencional");
        }

        System.out.println("-------------------------");
    }

    private static void listarClientes() {

        System.out.println("\n===== CLIENTES CADASTRADOS =====");

        List<Cliente> clientes = banco.getClientes();

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        for (Cliente cliente : clientes) {
            exibirCliente(cliente);
        }

        System.out.println("Total de clientes: " + clientes.size());
    }

    private static void buscarCliente() {

        System.out.println("\n===== BUSCAR CLIENTE =====");

        try {

            Cliente cliente = localizarTitular();

            exibirCliente(cliente);

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // ==========================================
    // MENU DE CONTAS BANCARIAS
    // ==========================================

    private static void menuContas() {

        int opcao;

        do {
            System.out.println("\n===== CONTAS BANCARIAS =====");
            System.out.println("1 - Cadastrar conta corrente");
            System.out.println("2 - Cadastrar conta poupanca");
            System.out.println("3 - Listar contas");
            System.out.println("4 - Buscar conta");
            System.out.println("0 - Voltar");
            System.out.print("Selecione uma opcao: ");

            opcao = lerOpcao();

            switch (opcao) {
                case 1 -> cadastrarContaCorrente();
                case 2 -> cadastrarContaPoupanca();
                case 3 -> listarContas();
                case 4 -> buscarConta();
                case 0 -> System.out.println("Retornando ao menu principal...");
                default -> System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private static void cadastrarContaCorrente() {

        System.out.println("\n===== CADASTRO DE CONTA CORRENTE =====");

        try {

            Cliente titular = localizarTitular();

            System.out.print("Numero da conta: ");
            String numeroConta = scanner.nextLine().trim();

            double limiteCredito = lerDouble("Limite de credito: R$ ");

            ContaCorrente conta = new ContaCorrente(
                numeroConta, titular, limiteCredito
            );

            banco.cadastrarConta(conta);

            System.out.println("Conta corrente cadastrada com sucesso!");

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void cadastrarContaPoupanca() {

        System.out.println("\n===== CADASTRO DE CONTA POUPANCA =====");

        try {

            Cliente titular = localizarTitular();

            System.out.print("Numero da conta: ");
            String numeroConta = scanner.nextLine().trim();

            double taxaRendimento = lerDouble("Taxa de rendimento (%): ");

            ContaPoupanca conta = new ContaPoupanca(
                numeroConta, titular, taxaRendimento
            );

            banco.cadastrarConta(conta);

            System.out.println("Conta poupanca cadastrada com sucesso!");

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void exibirConta(ContaBancaria conta) {

        System.out.println("Numero: " + conta.getNumeroConta());
        System.out.println("Titular: " + conta.getTitular().getNome());
        System.out.printf("Saldo: R$ %.2f%n", conta.getSaldo());

        System.out.println(
            "Status: " + (conta.isAtiva() ? "Ativa" : "Inativa")
        );

        if (conta instanceof ContaCorrente corrente) {

            System.out.println("Tipo: Conta Corrente");

            System.out.printf(
                "Limite de credito: R$ %.2f%n",
                corrente.getLimiteCredito()
            );

        } else if (conta instanceof ContaPoupanca poupanca) {

            System.out.println("Tipo: Conta Poupanca");

            System.out.printf(
                "Taxa de rendimento: %.2f%%%n",
                poupanca.getTaxaRendimento()
            );
        }

        System.out.println("-------------------------");
    }

    private static void listarContas() {

        System.out.println("\n===== CONTAS CADASTRADAS =====");

        List<ContaBancaria> contas = banco.getContas();

        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
            return;
        }

        for (ContaBancaria conta : contas) {
            exibirConta(conta);
        }

        System.out.println("Total de contas: " + contas.size());
    }

    private static void buscarConta() {

        System.out.println("\n===== BUSCAR CONTA =====");

        try {

            ContaBancaria conta = localizarConta();

            exibirConta(conta);

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // ==========================================
    // MENU DE OPERACOES BANCARIAS
    // ==========================================

    private static void menuOperacoes() {

        int opcao;

        do {
            System.out.println("\n===== OPERACOES BANCARIAS =====");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Transferir");
            System.out.println("4 - Aplicar rendimento");
            System.out.println("0 - Voltar");
            System.out.print("Selecione uma opcao: ");

            opcao = lerOpcao();

            switch (opcao) {
                case 1 -> depositar();
                case 2 -> sacar();
                case 3 -> transferir();
                case 4 -> aplicarRendimento();
                case 0 -> System.out.println("Retornando ao menu principal...");
                default -> System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private static void depositar() {

        System.out.println("\n===== DEPOSITO =====");

        try {

            ContaBancaria conta = localizarConta();

            double valor = lerDouble("Valor do deposito: R$ ");

            conta.depositar(valor);

            System.out.println("Deposito realizado com sucesso!");

            System.out.printf(
                "Saldo atual: R$ %.2f%n",
                conta.getSaldo()
            );

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void sacar() {

        System.out.println("\n===== SAQUE =====");

        try {

            ContaBancaria conta = localizarConta();

            double valor = lerDouble("Valor do saque: R$ ");

            conta.sacar(valor);

            System.out.println("Saque realizado com sucesso!");

            System.out.printf(
                "Saldo atual: R$ %.2f%n",
                conta.getSaldo()
            );

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void transferir() {

        System.out.println("\n===== TRANSFERENCIA =====");

        try {

            ContaBancaria origem = localizarConta(
                "Numero da conta de origem: "
            );

            ContaBancaria destino = localizarConta(
                "Numero da conta de destino: "
            );

            double valor = lerDouble("Valor da transferencia: R$ ");

            double tarifa = origem.calcularTarifa(valor);

            double valorTotal = valor + tarifa;

            System.out.println("\n===== RESUMO DA TRANSFERENCIA =====");

            System.out.println(
                "Origem: " + origem.getTitular().getNome()
            );

            System.out.println(
                "Destino: " + destino.getTitular().getNome()
            );

            System.out.printf("Valor: R$ %.2f%n", valor);
            System.out.printf("Tarifa: R$ %.2f%n", tarifa);
            System.out.printf("Total: R$ %.2f%n", valorTotal);

            System.out.print("Confirmar transferencia (S/N)? ");
            String confirmacao = scanner.nextLine().trim();

            if (!confirmacao.equalsIgnoreCase("S")) {
                System.out.println("Transferencia cancelada.");
                return;
            }

            origem.transferir(destino, valor);

            System.out.println("Transferencia realizada com sucesso!");

            System.out.printf(
                "Saldo atual da origem: R$ %.2f%n",
                origem.getSaldo()
            );

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void aplicarRendimento() {

        System.out.println("\n===== APLICAR RENDIMENTO =====");

        try {

            ContaBancaria conta = localizarConta();

            if (conta instanceof ContaPoupanca poupanca) {

                double saldoAnterior = poupanca.getSaldo();

                poupanca.aplicarRendimento();

                double rendimento =
                    poupanca.getSaldo() - saldoAnterior;

                if (rendimento <= 0) {
                    System.out.println("Nenhum rendimento aplicado.");
                    return;
                }

                System.out.println("Rendimento aplicado com sucesso!");

                System.out.printf(
                    "Rendimento: R$ %.2f%n",
                    rendimento
                );

                System.out.printf(
                    "Saldo atual: R$ %.2f%n",
                    poupanca.getSaldo()
                );

            } else {
                System.out.println(
                    "Apenas contas poupanca possuem rendimento."
                );
            }

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // ==========================================
    // MENU DE GERENCIAMENTO DE CONTAS
    // ==========================================

    private static void menuGerenciarConta() {

        int opcao;

        do {
            System.out.println("\n===== GERENCIAR CONTA =====");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Consultar historico");
            System.out.println("3 - Ativar conta");
            System.out.println("4 - Desativar conta");
            System.out.println("0 - Voltar");
            System.out.print("Selecione uma opcao: ");

            opcao = lerOpcao();

            switch (opcao) {
                case 1 -> consultarSaldo();
                case 2 -> consultarHistorico();
                case 3 -> ativarConta();
                case 4 -> desativarConta();
                case 0 -> System.out.println("Retornando ao menu principal...");
                default -> System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    private static void consultarSaldo() {

        System.out.println("\n===== CONSULTAR SALDO =====");

        try {

            ContaBancaria conta = localizarConta();

            System.out.println(
                "Titular: " + conta.getTitular().getNome()
            );

            System.out.println(
                "Conta: " + conta.getNumeroConta()
            );

            System.out.printf(
                "Saldo atual: R$ %.2f%n",
                conta.getSaldo()
            );

            if (conta instanceof ContaCorrente corrente) {

                System.out.printf(
                    "Limite de credito: R$ %.2f%n",
                    corrente.getLimiteCredito()
                );

                double saldoDisponivel =
                    corrente.getSaldo() + corrente.getLimiteCredito();

                System.out.printf(
                    "Saldo disponivel para saque: R$ %.2f%n",
                    saldoDisponivel
                );
            }

            System.out.println(
                "Status: " + (conta.isAtiva() ? "Ativa" : "Inativa")
            );

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void consultarHistorico() {

        System.out.println("\n===== HISTORICO DE TRANSACOES =====");

        try {

            ContaBancaria conta = localizarConta();

            List<Transacao> historico = conta.getHistoricoTransacoes();

            System.out.println(
                "Titular: " + conta.getTitular().getNome()
            );

            System.out.println(
                "Conta: " + conta.getNumeroConta()
            );

            if (historico.isEmpty()) {
                System.out.println("Nenhuma transacao registrada.");
                return;
            }

            for (Transacao transacao : historico) {

                System.out.println("-------------------------");

                System.out.println(
                    "Data: " +
                    transacao.getDataHora().format(formatadorData)
                );

                System.out.println(
                    "Tipo: " + transacao.getTipo()
                );

                System.out.printf(
                    "Valor: R$ %.2f%n",
                    transacao.getValor()
                );

                System.out.println(
                    "Descricao: " + transacao.getDescricao()
                );
            }

            System.out.println("-------------------------");

            System.out.println(
                "Total de transacoes: " + historico.size()
            );

            System.out.printf(
                "Saldo atual: R$ %.2f%n",
                conta.getSaldo()
            );

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void ativarConta() {

        System.out.println("\n===== ATIVAR CONTA =====");

        try {

            ContaBancaria conta = localizarConta();

            conta.ativarConta();

            System.out.println("Conta ativada com sucesso!");

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void desativarConta() {

        System.out.println("\n===== DESATIVAR CONTA =====");

        try {

            ContaBancaria conta = localizarConta();

            conta.desativarConta();

            System.out.println("Conta desativada com sucesso!");

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
