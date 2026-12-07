package rangoja.dominio;

import java.math.BigDecimal;

/**
 * Um item do cardápio de um restaurante (RF01).
 *
 * <p>É imutável: depois de criado, seus dados não mudam. Usamos
 * {@link BigDecimal} para o preço porque valores monetários não devem
 * usar {@code double} (erros de arredondamento).</p>
 */
public class ItemCardapio {
    private final String nome;
    private final String descricao;
    private final BigDecimal preco;
    private final String categoria;
    private final int tempoPreparoMinutos;

    public ItemCardapio(String nome, String descricao, BigDecimal preco,
                        String categoria, int tempoPreparoMinutos) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        this.tempoPreparoMinutos = tempoPreparoMinutos;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getTempoPreparoMinutos() {
        return tempoPreparoMinutos;
    }

    @Override
    public String toString() {
        return nome + " (R$ " + preco + ")";
    }
}
