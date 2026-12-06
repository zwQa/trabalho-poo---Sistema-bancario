package br.com.sistemabancario.model;

public class ContaPoupanca extends ContaBancaria {

        private double taxaRendimento;

        public ContaPoupanca(String numeroConta, Cliente titular, double taxaRendimento) {
            super(numeroConta, titular);
            setTaxaRendimento(taxaRendimento);
        }

        public ContaPoupanca(String numeroConta, Cliente titular) {
            this(numeroConta, titular, 0.5);
        }
    
        public double getTaxaRendimento() {
            return taxaRendimento;
        }

        public void setTaxaRendimento(double taxaRendimento) {
            if(taxaRendimento < 0 || taxaRendimento > 100 || !Double.isFinite(taxaRendimento)) {
                throw new IllegalArgumentException("valor invalido");
            }
            this.taxaRendimento = taxaRendimento;
        }

        public void aplicarRendimento() {
            if (!isAtiva()) {
                throw new IllegalStateException("Conta deve estar ativa");
            }       

            double rendimento = calcularRendimento();

            if (rendimento > 0) {
                depositar(
                    rendimento,
                    "rendimento",
                    "Rendimento aplicado na conta poupança"
                );
            }
        }
        
        @Override 
        public double calcularRendimento() {
            return getSaldo()*(taxaRendimento/100.0);

        }
}
