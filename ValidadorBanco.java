public class ValidadorBanco extends Validador {
    @Override
    protected boolean executarValidacao(DocumentoFiscal doc) {
        System.out.println("Validando duplicidade no banco...");
        doc.setInseridoBanco(true);
        return true;
    }

    @Override
    protected void onFalha(DocumentoFiscal doc) {
        if (doc.isInseridoBanco()) {
            System.out.println("↩Rollback: remoção do registro inserido no banco.");
            doc.setInseridoBanco(false);
        }
    }
}
