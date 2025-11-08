public class ValidadorRegrasFiscais extends Validador {
    @Override
    protected boolean executarValidacao(DocumentoFiscal doc) {
        System.out.println("Validando regras fiscais...");
        return true;
    }
}
