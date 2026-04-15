public class TestePessoaFornecedor {
    public static void main(String[] args) {
        Pessoa joao = new Pessoa("João", "Rua Guarani 321", "91234-5678");

        Fornecedor marcos = new Fornecedor();
        marcos.setNome("Marcos");
        marcos.setEndereco("Rua das borboletas 762");
        marcos.setTelefone("4002-8922");
        marcos.setValorCredito(720.0);
        marcos.setValorDivida(220.0);

        System.out.println(marcos.getNome());
        System.out.println("Endereço: " + marcos.getEndereco());
        System.out.println("Telefone: " + marcos.getTelefone());
        System.out.println("Valor Creditado: " + marcos.getValorCredito());
        System.out.println("Valor Divida: " + marcos.getValorDivida());
        System.out.println("Saldo: " + marcos.obterSaldo());

        System.out.println(joao.getNome());
        System.out.println("Endereço: " + joao.getEndereco());
        System.out.println("Telefone: " + joao.getTelefone());
    }
}
