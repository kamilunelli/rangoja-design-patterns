package rangoja.pagamento;

public interface ProvedorPagamento {
    ProcessadorPagamento criarProcessador();
    GeradorComprovante criarComprovante();
    ValidadorAntifraude criarAntifraude();
}
