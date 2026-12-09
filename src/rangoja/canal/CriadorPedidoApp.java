package rangoja.canal;

import rangoja.dominio.Pedido;

import java.math.BigDecimal;

public class CriadorPedidoApp extends CriadorPedido {

    @Override
    protected Pedido criarPedido(String id) {
        // App: tem entrega, sem taxa de atendimento.
        return new Pedido(id, "APP", true, BigDecimal.ZERO);
    }
}