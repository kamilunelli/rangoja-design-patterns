package rangoja.pagamento;

import java.math.BigDecimal;

public class ComprovantePagFacil implements GeradorComprovante {

    @Override
    public String gerar(String idPedido, BigDecimal valor) {
        return "[PagFacil] comprovante do pedido " + idPedido + " - R$ " + valor;
    }
}
