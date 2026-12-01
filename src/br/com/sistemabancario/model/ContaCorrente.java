package br.com.sistemabancario.model;

public class ContaCorrente extends ContaBancaria {

        private double limiteCredito;

        public ContaCorrente(String numeroConta, Cliente titular, double limeteCredito) {
            super(numeroConta, titular);
            setLimiteCredito(limeteCredito);
        }
    
        public ContaCorrente(String numeroConta, Cliente titular) {
            this(numeroConta, titular, 500.00);
        }

        public double getLimeteCredito() {
            return limiteCredito;
        }

        public void setLimiteCredito(double limiteCredito) {
            if(limiteCredito < 0 || !Double.isFinite(limiteCredito)){
                throw new IllegalArgumentException("limte deve ser maior que zero");
            }
            this.limiteCredito = limiteCredito;
        }

        @Override 
        public boolean podeSacar(double valor) {
            return (limiteCredito + getSaldo()) >= valor;
        }

        @Override 
        public double calcularRendimento() {
            return 0.0;
        }
    }
