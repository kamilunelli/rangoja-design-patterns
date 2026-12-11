package rangoja.pagamento;

import java.math.BigDecimal;

public interface GeradorComprovante {
    String gerar(String idPedido, BigDecimal valor);
}
