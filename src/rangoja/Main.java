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
import rangoja.pagamento.BancoDoValeFactory;
import rangoja.pagamento.GeradorComprovante;
import rangoja.pagamento.PagFacilFactory;
import rangoja.pagamento.ProcessadorPagamento;
import rangoja.pagamento.ProvedorPagamento;
import rangoja.pagamento.ValidadorAntifraude;

import java.math.BigDecimal;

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
        Pedido pedido = criador.abrirPedido(gerador.proximoId(), restaurante.getCardapio());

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
            Pedido p = c.abrirPedido(gerador.proximoId(), restaurante.getCardapio());
            System.out.println(p.getId()
                    + " | canal " + p.getCanal()
                    + " | entrega: " + (p.temEntrega() ? "sim" : "não")
                    + " | taxa atendimento: R$ " + p.getTaxaAtendimento());
        }

        // RF05 - Abstract Factory (pagamento)
        System.out.println();
        System.out.println("=== Abstract Factory (pagamento) ===");

        BigDecimal valorPago = pedido.calcularSubtotal()
                .add(taxa)
                .add(pedido.getTaxaAtendimento());

        ProvedorPagamento[] provedores = {
                new PagFacilFactory(),
                new BancoDoValeFactory()
        };
        for (ProvedorPagamento provedor : provedores) {
            ProcessadorPagamento processador = provedor.criarProcessador();
            GeradorComprovante comprovante = provedor.criarComprovante();
            ValidadorAntifraude antifraude = provedor.criarAntifraude();

            if (antifraude.aprovar(valorPago)) {
                processador.processar(valorPago);
                System.out.println(comprovante.gerar(pedido.getId(), valorPago));
            } else {
                System.out.println("Pagamento recusado pelo antifraude (R$ " + valorPago + ")");
            }
        }
    }
}
