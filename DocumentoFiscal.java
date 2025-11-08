public class DocumentoFiscal {
    private String numero;
    private boolean valido;
    private boolean inseridoBanco;

    public DocumentoFiscal(String numero) {
        this.numero = numero;
        this.valido = true;
        this.inseridoBanco = false;
    }

    public String getNumero() { return numero; }
    public boolean isValido() { return valido; }
    public void setValido(boolean v) { this.valido = v; }

    public boolean isInseridoBanco() { return inseridoBanco; }
    public void setInseridoBanco(boolean inseridoBanco) { this.inseridoBanco = inseridoBanco; }
}
