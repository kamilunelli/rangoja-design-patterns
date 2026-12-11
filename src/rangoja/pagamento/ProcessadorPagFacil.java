package rangoja.pagamento;

import java.math.BigDecimal;

public class ProcessadorPagFacil implements ProcessadorPagamento {

    @Override
    public void processar(BigDecimal valor) {
        System.out.println("PagFacil: pagamento de R$ " + valor + " aprovado");
    }
}
