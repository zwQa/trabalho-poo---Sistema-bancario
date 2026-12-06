package br.com.sistemabancario.strategy;

import br.com.sistemabancario.interfaces.EstrategiaTarifa;

public class TarifaPremium implements EstrategiaTarifa {

    private final double desconto;
    private final TarifaPadrao tarifaPadrao;

    public TarifaPremium(double desconto) {
        if (desconto < 0 || desconto > 100 || !Double.isFinite(desconto)) {
            throw new IllegalArgumentException("Desconto da tarifa deve estar entre 0 e 100");
        }
        this.desconto = desconto;
        this.tarifaPadrao = new TarifaPadrao();
    }

    @Override
    public double calcularTarifa(double valor) {
 
        double tarifaPadraoCalculada = tarifaPadrao.calcularTarifa(valor);
        return tarifaPadraoCalculada * (1 - this.desconto / 100.0);
    }
    
}
