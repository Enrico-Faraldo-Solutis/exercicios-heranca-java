public class TesteEmpregado {
    public static void main(String[] args) {
        Empregado julius = new Empregado();

        julius.setNome("Julius");
        julius.setEndereco("Brooklyn");
        julius.setTelefone("0800-777-7000");
        julius.setCodigoSetor(1);
        julius.setSalarioBase(500.0);
        julius.setImposto(90.0);

        System.out.println(julius.getNome());
        System.out.println("Endereço: " + julius.getEndereco());
        System.out.println("Telefone: " + julius.getTelefone());
        System.out.println("Código Setor: " + julius.getCodigoSetor());
        System.out.println("Salário Base: " + julius.getSalarioBase());
        System.out.println("Imposto: " + julius.getImposto());
        System.out.println("Salário: " + julius.calcularSalario());
    }
}
