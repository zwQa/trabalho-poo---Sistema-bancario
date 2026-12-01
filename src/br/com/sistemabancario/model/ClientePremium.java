package br.com.sistemabancario.model;

public class ClientePremium extends Cliente {

        private double descontoTarifa;

        // Construtor com desconto personalizado
        public ClientePremium(String nome, String cpf, String email, double descontoTarifa) {
            super(nome, cpf, email);
            setDescontoTarifa(descontoTarifa);
        }

        // Construtor com desconto padrao
        public ClientePremium(String nome, String cpf, String email){
            this(nome, cpf, email, 10);
        }

        //getters e setters 
        public double getDescontoTarifa() {
            return descontoTarifa;
        }

        public void setDescontoTarifa(double descontoTarifa) {
            if (descontoTarifa < 0 || descontoTarifa > 100) {
                    throw new IllegalArgumentException("Desconto da tarifa deve estar entre 0 e 100");
                }
            this.descontoTarifa = descontoTarifa;
        }

    
}
