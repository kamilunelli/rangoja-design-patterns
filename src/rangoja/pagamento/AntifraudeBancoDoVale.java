package rangoja.pagamento;

import java.math.BigDecimal;

public class AntifraudeBancoDoVale implements ValidadorAntifraude {

    private static final BigDecimal LIMITE = new BigDecimal("1000.00");

    @Override
    public boolean aprovar(BigDecimal valor) {
        return valor.compareTo(LIMITE) <= 0;
    }
}
