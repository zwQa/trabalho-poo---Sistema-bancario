package br.com.sistemabancario.model;

import java.time.LocalDateTime;


public class Transacao {

        private String tipo;
        private double valor;
        private LocalDateTime dataHora;
        private String descricao;
    
        public Transacao(String tipo, double valor, String descricao) {
            if(tipo == null || tipo.isEmpty()) {
                throw new IllegalArgumentException("tipo não pode ser nulo ou vazio");
            }
            if(valor < 0 || !Double.isFinite(valor)) {
                throw new IllegalArgumentException("valor deve ser maior ou igual a 0 e finito");
            }
            if(descricao == null || descricao.isEmpty()) {
                throw new IllegalArgumentException("descricao não pode ser nulo ou vazio");
            }
            this.tipo = tipo;
            this.valor = valor;
            this.descricao = descricao;
            this.dataHora = LocalDateTime.now();
        }

        public String getTipo() {
            return tipo;
        }

        public double getValor() {
            return valor;
        }

        public LocalDateTime getDataHora() {
            return dataHora;
        }

        public String getDescricao() {
            return descricao;
        }


}
