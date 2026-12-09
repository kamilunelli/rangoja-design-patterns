package rangoja.canal;

import rangoja.dominio.Pedido;

import java.math.BigDecimal;

public class CriadorPedidoTelefone extends CriadorPedido {

    private static final BigDecimal TAXA_ATENDIMENTO = new BigDecimal("3.00");

    @Override
    protected Pedido criarPedido(String id) {
        // Telefone: tem entrega E cobra taxa de atendimento.
        return new Pedido(id, "TELEFONE", true, TAXA_ATENDIMENTO);
    }
}