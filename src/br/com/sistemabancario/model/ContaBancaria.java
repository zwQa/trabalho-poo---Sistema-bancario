package br.com.sistemabancario.model;

public abstract class ContaBancaria {

        private String numeroConta;
        private Cliente titular;
        private double saldo;
        private boolean ativa;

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
            saldo = 0.0;
            ativa = true;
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

        public void depositar(double valor) {
            if(!ativa){
                throw new IllegalStateException("Conta deve estar ativa");
            }
            if(valor <= 0 || !Double.isFinite(valor)) {
                throw new IllegalArgumentException("o valor deve ser maior que 0 e finito");
            }
            this.saldo += valor;
            
        }
}
