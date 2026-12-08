package rangoja.dominio;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Um pedido feito por um cliente, com um ou mais itens (RF02).
 *
 * <p>Guarda o canal de origem, se tem entrega e a taxa de atendimento —
 * dados definidos pelo criador de cada canal (Factory Method — RF04).</p>
 */
public class Pedido {
    private final String id;
    private final String canal;
    private final boolean temEntrega;
    private final BigDecimal taxaAtendimento;
    private final List<ItemCardapio> itens = new ArrayList<>();

    public Pedido(String id, String canal, boolean temEntrega, BigDecimal taxaAtendimento) {
        this.id = id;
        this.canal = canal;
        this.temEntrega = temEntrega;
        this.taxaAtendimento = taxaAtendimento;
    }

    public String getId() {
        return id;
    }

    public String getCanal() {
        return canal;
    }

    public boolean temEntrega() {
        return temEntrega;
    }

    public BigDecimal getTaxaAtendimento() {
        return taxaAtendimento;
    }

    public void adicionarItem(ItemCardapio item) {
        itens.add(item);
    }

    public List<ItemCardapio> getItens() {
        return Collections.unmodifiableList(itens);
    }

    /**
     * Soma o preço de todos os itens do pedido.
     *
     * @return o subtotal (sem taxas) como {@link BigDecimal}
     */
    public BigDecimal calcularSubtotal() {
        BigDecimal subtotal = BigDecimal.ZERO;
        for (ItemCardapio item : itens) {
            subtotal = subtotal.add(item.getPreco());
        }
        return subtotal;
    }
}