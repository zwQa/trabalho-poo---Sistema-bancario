package br.com.sistemabancario.interfaces;

import br.com.sistemabancario.model.ContaBancaria;

public interface OperacoesBancarias {

    void depositar(double valor);

    void sacar(double valor);

    void transferir(ContaBancaria destino, double valor);
    
}
