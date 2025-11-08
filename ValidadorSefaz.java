public class ValidadorSefaz extends Validador {
    @Override
    protected boolean executarValidacao(DocumentoFiscal doc) {
        System.out.println("Consultando SEFAZ online...");
        return false; // simula falha pra testar rollback
    }
}
