package rangoja.pagamento;

public class PagFacilFactory implements ProvedorPagamento {

    @Override
    public ProcessadorPagamento criarProcessador() {
        return new ProcessadorPagFacil();
    }

    @Override
    public GeradorComprovante criarComprovante() {
        return new ComprovantePagFacil();
    }

    @Override
    public ValidadorAntifraude criarAntifraude() {
        return new AntifraudePagFacil();
    }
}
