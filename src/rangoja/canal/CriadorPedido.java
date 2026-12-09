package rangoja.canal;

import rangoja.dominio.ItemCardapio;
import rangoja.dominio.Pedido;

import java.util.List;

public abstract class CriadorPedido {

    protected abstract Pedido criarPedido(String id);

    public final Pedido abrirPedido(String id, List<ItemCardapio> itens) {
        if (itens.isEmpty()) {
            throw new IllegalArgumentException("O pedido precisa ter pelo menos um item.");
        }
        Pedido pedido = criarPedido(id);      // aqui o canal decide
        for (ItemCardapio item : itens) {
            pedido.adicionarItem(item);
        }
        return pedido;
    }
}