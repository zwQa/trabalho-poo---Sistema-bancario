package br.com.sistemabancario.model;

import br.com.sistemabancario.interfaces.OperacoesBancarias;
import java.util.List;
import java.util.ArrayList;
import br.com.sistemabancario.interfaces.EstrategiaTarifa;
import br.com.sistemabancario.strategy.TarifaPadrao;
import br.com.sistemabancario.strategy.TarifaPremium;

public abstract class ContaBancaria implements OperacoesBancarias{

        private String numeroConta;
        private Cliente titular;
        private double saldo;
        private boolean ativa;
        private List<Transacao> historicoTransacoes;
        private final EstrategiaTarifa estrategiaTarifa;

        //Construtores
        public ContaBancaria(String numeroConta, Cliente titular) {
            if (numeroConta == null || numeroConta.trim().isEmpty()){
                throw new IllegalArgumentException("Numero da conta nao pode estar vazia!");
            }
            if (titular == null) {
                throw new IllegalArgumentException("titular nao pode ser nulo");
            }
            this.numeroConta = numeroConta;
            this.titular = titular;
            this.historicoTransacoes = new ArrayList<>();
            saldo = 0.0;
            ativa = true;

            if (titular instanceof ClientePremium premiumv ) {
                this.estrategiaTarifa = new TarifaPremium(premiumv.getDescontoTarifa());
            } else {
                this.estrategiaTarifa = new TarifaPadrao();
            }
        }
    
        //getters
        public String getNumeroConta()  {
            return numeroConta;
        }

        public Cliente getTitular() {
            return titular;
        }

        public double getSaldo() {
            return saldo;
        }

        public boolean isAtiva() {
            return ativa;
        }

        public List<Transacao> getHistoricoTransacoes() {
            return List.copyOf(historicoTransacoes);
        }

        @Override
        public void depositar(double valor) {
            depositar(valor, "deposito", "Deposito realizado");
        }

        protected void depositar(double valor, String tipo, String descricao) {
            if(!ativa){
                throw new IllegalStateException("Conta deve estar ativa");
            }

            if(valor <= 0 || !Double.isFinite(valor)) {
                throw new IllegalArgumentException("o valor deve ser maior que 0 e finito");
            }

            this.saldo += valor;

            registrarTransacao(tipo, valor, descricao);
        }

        public boolean podeSacar(double valor) {
            return saldo >= valor;
        }

        @Override
        public void sacar(double valor) {
            sacar(valor, "saque", "Saque realizado");
        }

        private void sacar(double valor, String tipo, String descricao) {
            if(!ativa) {
                throw new IllegalStateException("Conta deve estar ativa!");
            }
            if(valor <= 0 || !Double.isFinite(valor)){
                throw new IllegalArgumentException("o valor deve ser maior que 0 e finito");
            }
            if(!podeSacar(valor)){
                throw new IllegalStateException("saldo insuficiente");
            }
            
            this.saldo -= valor;

            registrarTransacao(tipo, valor, descricao);
        } 

        @Override
        public void transferir(ContaBancaria destino, double valor) {
            if(destino == null){
                throw new IllegalArgumentException("conta destino nao pode ser nula");
            }
            if(!destino.isAtiva()){
                throw new IllegalStateException("Conta de destino deve estar ativa");
            }
            if(destino .getNumeroConta().equals(this.getNumeroConta())){
                throw new IllegalArgumentException("nao pode transferir para a mesma conta");
            }

            double tarifa = calcularTarifa(valor);
            double valorTotal = valor + tarifa;

            if (!Double.isFinite(valorTotal)) {
                throw new IllegalArgumentException("valor total invalido");
            }

            if (!podeSacar(valorTotal)) {
                throw new IllegalStateException("saldo insuficiente para transferencia e tarifa");
            }

            this.sacar(
                valor, "transferencia", "Transferencia para conta: " + destino.getNumeroConta()
            );
            destino.depositar(
                valor, "transferencia", "Transferencia recebida da conta: " + this.getNumeroConta()
            );

            if (tarifa > 0) {
                this.sacar(
                    tarifa, "tarifa", "Tarifa de transferencia para conta: " + destino.getNumeroConta()
                );
            }
        }

        public void ativarConta() {
            if(ativa) {
                throw new IllegalStateException("Conta ja esta ativa");
            }
            this.ativa = true;
        }

        public void desativarConta() {
            if(!ativa) {
                throw new IllegalStateException("Conta ja esta inativa");
            }
            if(saldo != 0) {
                throw new IllegalStateException("Conta nao pode ser inativada, ainda possui saldo.");
            }
            this.ativa = false;
        }

        public abstract double calcularRendimento();

        private void registrarTransacao(String tipo, double valor, String descricao) {
            Transacao transacao = new Transacao(tipo, valor, descricao);
            historicoTransacoes.add(transacao);
        }

        public double calcularTarifa(double valor) {
            return estrategiaTarifa.calcularTarifa(valor);
        }
}
