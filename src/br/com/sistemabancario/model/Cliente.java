package br.com.sistemabancario.model;

public class Cliente extends Pessoa{

        private String email;

        public Cliente(String nome, String cpf, String email) {
            super(nome, cpf);
            setEmail(email);
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }
}
