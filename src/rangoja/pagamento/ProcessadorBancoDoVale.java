package rangoja.pagamento;

import java.math.BigDecimal;

public class ProcessadorBancoDoVale implements ProcessadorPagamento {

    @Override
    public void processar(BigDecimal valor) {
        System.out.println("Banco do Vale: debito de R$ " + valor + " confirmado");
    }
}
