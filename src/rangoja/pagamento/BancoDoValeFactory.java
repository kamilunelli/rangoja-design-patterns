package rangoja.pagamento;

public class BancoDoValeFactory implements ProvedorPagamento {

    @Override
    public ProcessadorPagamento criarProcessador() {
        return new ProcessadorBancoDoVale();
    }

    @Override
    public GeradorComprovante criarComprovante() {
        return new ComprovanteBancoDoVale();
    }

    @Override
    public ValidadorAntifraude criarAntifraude() {
        return new AntifraudeBancoDoVale();
    }
}
