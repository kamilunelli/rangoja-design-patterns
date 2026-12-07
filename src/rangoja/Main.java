package rangoja;

import rangoja.dominio.ItemCardapio;
import rangoja.dominio.Pedido;
import rangoja.dominio.Restaurante;

import java.math.BigDecimal;

/**
 * Ponto de entrada da aplicação de console do RangoJá.
 *
 * <p>Por enquanto exercita apenas o básico (RF01 e RF02): cadastrar um
 * restaurante com itens de cardápio e montar um pedido calculando o subtotal.
 * À medida que os padrões forem implementados, este {@code main} vai crescer
 * para demonstrar Singleton (RF03), Factory Method (RF04) e Abstract Factory (RF05).</p>
 */
public class Main {
    public static void main(String[] args) {
        // RF01 — cadastrar restaurante e itens de cardápio
        Restaurante restaurante = new Restaurante("Cantina do Vale");
        restaurante.adicionarItem(new ItemCardapio(
                "Marmita Executiva", "Arroz, feijão, carne e salada",
                new BigDecimal("24.90"), "Refeição", 20));
        restaurante.adicionarItem(new ItemCardapio(
                "Refrigerante Lata", "350 ml",
                new BigDecimal("6.00"), "Bebida", 1));

        System.out.println("Restaurante: " + restaurante.getNome());
        System.out.println("Cardápio:");
        for (ItemCardapio item : restaurante.getCardapio()) {
            System.out.println("  - " + item
                    + " | " + item.getCategoria()
                    + " | " + item.getTempoPreparoMinutos() + " min");
        }

        // RF02 — criar pedido com um ou mais itens e calcular o subtotal
        Pedido pedido = new Pedido();
        for (ItemCardapio item : restaurante.getCardapio()) {
            pedido.adicionarItem(item);
        }

        System.out.println();
        System.out.println("Pedido com " + pedido.getItens().size() + " item(ns)");
        System.out.println("Subtotal: R$ " + pedido.calcularSubtotal());
    }
}
