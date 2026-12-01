package Operacoes;

import Robo.Robo;

public class ModoComCarga implements ModoOperacao {
    private ModoOperacao modoBase;

    public ModoComCarga(ModoOperacao modoBase) {
        if (modoBase == null) {
            throw new IllegalArgumentException("O modo base não pode ser nulo");
        }
        this.modoBase = modoBase;
    }

    @Override
    public int calcularGasto(Robo robo) {
        return modoBase.calcularGasto(robo) - 3;
    }
}
