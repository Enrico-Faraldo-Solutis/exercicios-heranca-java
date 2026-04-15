public class TesteOperario {
    public static void main(String[] args) {
        Operario jair = new Operario();

        jair.setNome("Jair");
        jair.setEndereco("Brasília");
        jair.setTelefone("91234-5678");
        jair.setCodigoSetor(1);
        jair.setSalarioBase(500.0);
        jair.setImposto(90.0);
        jair.setValorProducao(1200.0);
        jair.setComissao(2.0);

        System.out.println(jair.getNome());
        System.out.println("Endereço: " + jair.getEndereco());
        System.out.println("Telefone: " + jair.getTelefone());
        System.out.println("Código Setor: " + jair.getCodigoSetor());
        System.out.println("Salário Base: " + jair.getSalarioBase());
        System.out.println("Imposto: " + jair.getImposto());
        System.out.println("Valor Produção: " + jair.getValorProducao());
        System.out.println("Comissão: " + jair.getComissao());
        System.out.println("Salário: " + jair.calcularSalario());
    }
}
