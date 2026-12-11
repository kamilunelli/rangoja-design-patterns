package rangoja.pagamento;

import java.math.BigDecimal;

public interface ValidadorAntifraude {
    boolean aprovar(BigDecimal valor);
}
