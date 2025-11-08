public class Main {
    public static void main(String[] args) {
        DocumentoFiscal doc = new DocumentoFiscal("NF123456");

       
        Validador schema = new ValidadorSchema();
        Validador cert = new ValidadorCertificado();
        Validador regras = new ValidadorRegrasFiscais();
        Validador banco = new ValidadorBanco();
        Validador sefaz = new ValidadorSefaz();

        schema.encadear(cert)
              .encadear(regras)
              .encadear(banco)
              .encadear(sefaz);

        System.out.println("=== Iniciando Validacao da NF-e ===");
        schema.validar(doc);
        System.out.println("=== Validacao Finalizada ===");
    }
}
