package br.com.sistemabancario.strategy;

import br.com.sistemabancario.interfaces.EstrategiaTarifa;

public class TarifaPadrao implements EstrategiaTarifa {

    private static final double TAXA_TARIFA = 0.02;
   
    @Override
    public double calcularTarifa(double valor) {
        if (valor <= 0 || !Double.isFinite(valor)) {
            throw new IllegalArgumentException("valor deve ser maior que 0 e finito");
        }
        return valor * TAXA_TARIFA;
    }
}
