public abstract class Validador {
    protected Validador proximo;
    protected static int falhasSeguidas = 0; // circuito global

    public Validador encadear(Validador proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public void validar(DocumentoFiscal doc) {
        if (falhasSeguidas >= 3) {
            System.out.println("Circuit Breaker ativado: cadeia interrompida após 3 falhas.");
            return;
        }

        try {
            boolean sucesso = executarValidacao(doc);

            if (sucesso) {
                falhasSeguidas = 0;
                if (proximo != null) proximo.validar(doc);
            } else {
                falhasSeguidas++;
                onFalha(doc);
            }

        } catch (Exception e) {
            falhasSeguidas++;
            System.out.println("Erro no validador: " + e.getMessage());
        }
    }

    protected abstract boolean executarValidacao(DocumentoFiscal doc) throws Exception;
    protected void onFalha(DocumentoFiscal doc) {}
}
