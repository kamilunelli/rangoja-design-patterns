package rangoja.canal;

import rangoja.dominio.Pedido;

import java.math.BigDecimal;

public class CriadorPedidoBalcao extends CriadorPedido {

    @Override
    protected Pedido criarPedido(String id) {
        // Balcão: NÃO tem entrega, sem taxa de atendimento.
        return new Pedido(id, "BALCAO", false, BigDecimal.ZERO);
    }
}