public class TesteAdministrador {
    public static void main(String[] args) {
        Administrador ademir = new Administrador();

        ademir.setNome("Ademir");
        ademir.setEndereco("Faria Lima");
        ademir.setTelefone("94090-7020");
        ademir.setCodigoSetor(1);
        ademir.setSalarioBase(10000.0);
        ademir.setImposto(1.0);
        ademir.setAjudaDeCusto(5000.0);

        System.out.println(ademir.getNome());
        System.out.println("Endereço: " + ademir.getEndereco());
        System.out.println("Telefone: " + ademir.getTelefone());
        System.out.println("Código Setor: " + ademir.getCodigoSetor());
        System.out.println("Salário Base: " + ademir.getSalarioBase());
        System.out.println("Imposto: " + ademir.getImposto());
        System.out.println("Ajuda de Custo: " + ademir.getAjudaDeCusto());
        System.out.println("Salário: " + ademir.calcularSalario());
    }
}
