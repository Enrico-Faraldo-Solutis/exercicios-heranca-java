public class TesteVendedor {
    public static void main(String[] args) {
        Vendedor renan = new Vendedor();

        renan.setNome("Renan");
        renan.setEndereco("São Paulo");
        renan.setTelefone("91234-5678");
        renan.setCodigoSetor(1);
        renan.setSalarioBase(1500.0);
        renan.setImposto(10.0);
        renan.setValorVendas(1200.0);
        renan.setComissao(2.0);

        System.out.println(renan.getNome());
        System.out.println("Endereço: " + renan.getEndereco());
        System.out.println("Telefone: " + renan.getTelefone());
        System.out.println("Código Setor: " + renan.getCodigoSetor());
        System.out.println("Salário Base: " + renan.getSalarioBase());
        System.out.println("Imposto: " + renan.getImposto());
        System.out.println("Valor Vendas: " + renan.getValorVendas());
        System.out.println("Comissão: " + renan.getComissao());
        System.out.println("Salário: " + renan.calcularSalario());
    }
}
