package rangoja;

import rangoja.config.ConfiguracaoPlataforma;
import rangoja.config.GeradorIdPedido;
import rangoja.dominio.CalculadoraTaxaServico;
import rangoja.dominio.ItemCardapio;
import rangoja.dominio.Pedido;
import rangoja.dominio.Restaurante;
import rangoja.canal.CriadorPedido;
import rangoja.canal.CriadorPedidoApp;
import rangoja.canal.CriadorPedidoBalcao;
import rangoja.canal.CriadorPedidoTelefone;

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
        GeradorIdPedido gerador = GeradorIdPedido.getInstance();
        // RF04 — o pedido agora nasce de um criador de canal (Factory Method)
        CriadorPedido criador = new CriadorPedidoApp();
        Pedido pedido = criador.criarPedido(gerador.proximoId());
        for (ItemCardapio item : restaurante.getCardapio()) {
            pedido.adicionarItem(item);
        }

        System.out.println();
        System.out.println("Pedido com " + pedido.getItens().size() + " item(ns)");
        System.out.println("Subtotal: R$ " + pedido.calcularSubtotal());

        //RF03 - Singleton
        System.out.println();
        System.out.println("=== Singleton ===");
        ConfiguracaoPlataforma config = ConfiguracaoPlataforma.getInstance();
        System.out.println("Mesma configuração? " + (config == ConfiguracaoPlataforma.getInstance()));
        System.out.println("Próximo ID: " + gerador.proximoId());

        //a configuracao eh entregue a calculadora
        CalculadoraTaxaServico calculadora = new CalculadoraTaxaServico(config);
        BigDecimal taxa = calculadora.calcular(pedido.calcularSubtotal());
        System.out.println("Taxa de serviço (" + config.taxaServicoPercentual() + "%): R$ " + taxa);

        // RF04 — demonstração dos três canais (Factory Method em ação)
        System.out.println();
        System.out.println("=== Factory Method (canais) ===");
        CriadorPedido[] canais = {
                new CriadorPedidoApp(),
                new CriadorPedidoBalcao(),
                new CriadorPedidoTelefone()
        };
        for (CriadorPedido c : canais) {
            Pedido p = c.criarPedido(gerador.proximoId());
            System.out.println(p.getId()
                    + " | canal " + p.getCanal()
                    + " | entrega: " + (p.temEntrega() ? "sim" : "não")
                    + " | taxa atendimento: R$ " + p.getTaxaAtendimento());
        }

    }
}
