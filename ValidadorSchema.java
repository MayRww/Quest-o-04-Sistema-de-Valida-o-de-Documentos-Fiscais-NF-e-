public class ValidadorSchema extends Validador {
    @Override
    protected boolean executarValidacao(DocumentoFiscal doc) {
        System.out.println(" Validando estrutura XML...");
        return true; // simulação de sucesso
    }
}
