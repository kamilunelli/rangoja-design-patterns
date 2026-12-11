package rangoja.pagamento;

import java.math.BigDecimal;

public interface ProcessadorPagamento {
    void processar(BigDecimal valor);
}
