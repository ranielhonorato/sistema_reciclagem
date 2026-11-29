package entities;

import java.math.BigDecimal;

public class MaterialSolicitado {
    private final String tipo;
    private final BigDecimal pesoKg;

    public MaterialSolicitado(String tipo, BigDecimal pesoKg) {
        this.tipo = tipo;
        this.pesoKg = pesoKg;
    }

    public String getTipo() {
        return tipo;
    }

    public BigDecimal getPesoKg() {
        return pesoKg;
    }
}
