package rangoja.dominio;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Um pedido feito por um cliente, com um ou mais itens (RF02).
 *
 * <p>Versão básica: guarda os itens e calcula o subtotal. Taxas por canal
 * (Factory Method — RF04) e pagamento (Abstract Factory — RF05) entram depois.</p>
 */
public class Pedido {
    private final String id;
    private final List<ItemCardapio> itens = new ArrayList<>();

    public Pedido(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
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
