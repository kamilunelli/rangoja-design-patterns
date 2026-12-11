package rangoja.pagamento;

import java.math.BigDecimal;

public class AntifraudePagFacil implements ValidadorAntifraude {

    private static final BigDecimal LIMITE = new BigDecimal("500.00");

    @Override
    public boolean aprovar(BigDecimal valor) {
        return valor.compareTo(LIMITE) <= 0;
    }
}
