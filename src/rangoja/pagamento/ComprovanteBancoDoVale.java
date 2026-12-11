package rangoja.pagamento;

import java.math.BigDecimal;

public class ComprovanteBancoDoVale implements GeradorComprovante {

    @Override
    public String gerar(String idPedido, BigDecimal valor) {
        return "Banco do Vale | Pedido " + idPedido + " | Total R$ " + valor;
    }
}
