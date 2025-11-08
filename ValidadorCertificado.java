public class ValidadorCertificado extends Validador {
    @Override
    protected boolean executarValidacao(DocumentoFiscal doc) {
        System.out.println("Validando certificado digital...");
        return true;
    }
}
