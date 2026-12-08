package rangoja.config;

import java.math.BigDecimal;

public final class ConfiguracaoPlataforma implements Configuracao {

    //unica copia, criada no comeco
    private static final ConfiguracaoPlataforma INSTANCIA = new ConfiguracaoPlataforma();

    private final BigDecimal taxaServicoPercentual = new BigDecimal("10");
    private final double raioMaximoEntregaKm = 8.0;

    //construtor privado
    private ConfiguracaoPlataforma() {}

    //porta de entrada, devolve sempre a mesma copia
    public static ConfiguracaoPlataforma getInstance() {
        return INSTANCIA;
    }

    @Override
    public BigDecimal taxaServicoPercentual() {
        return taxaServicoPercentual;
    }

    @Override
    public double raioMaximoEntregaKm() {
        return raioMaximoEntregaKm;
    }
}