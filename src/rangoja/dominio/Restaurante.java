package rangoja.dominio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Um restaurante cadastrado na plataforma, com seu cardápio (RF01).
 */
public class Restaurante {
    private final String nome;
    private final List<ItemCardapio> cardapio = new ArrayList<>();

    public Restaurante(String nome) {
        this.nome = nome;
    }

    public void adicionarItem(ItemCardapio item) {
        cardapio.add(item);
    }

    public String getNome() {
        return nome;
    }

    /**
     * Devolve o cardápio como lista somente-leitura, para ninguém
     * alterar os itens por fora da classe.
     */
    public List<ItemCardapio> getCardapio() {
        return Collections.unmodifiableList(cardapio);
    }
}
