package rangoja.dominio;

import rangoja.config.Configuracao;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculadoraTaxaServico {

    private final Configuracao config;

    //recebe config de fora
    public CalculadoraTaxaServico(Configuracao config) {
        this.config = config;
    }

    public BigDecimal calcular(BigDecimal subtotal) {
        return subtotal
                .multiply(config.taxaServicoPercentual())
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }
}