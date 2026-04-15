public class Vendedor extends Empregado{
    protected Double valorVendas;
    protected Double comissao;

    public Vendedor() {
    }

    public Vendedor(Double valorVendas, Double comissao) {
        this.valorVendas = valorVendas;
        this.comissao = comissao;
    }

    public Vendedor(Integer codigoSetor, Double salarioBase, Double imposto, Double valorVendas, Double comissao) {
        super(codigoSetor, salarioBase, imposto);
        this.valorVendas = valorVendas;
        this.comissao = comissao;
    }

    public Vendedor(String nome, String endereco, String telefone, Integer codigoSetor, Double salarioBase, Double imposto, Double valorVendas, Double comissao) {
        super(nome, endereco, telefone, codigoSetor, salarioBase, imposto);
        this.valorVendas = valorVendas;
        this.comissao = comissao;
    }

    public Vendedor(String nome, String telefone, Integer codigoSetor, Double salarioBase, Double imposto, Double valorVendas, Double comissao) {
        super(nome, telefone, codigoSetor, salarioBase, imposto);
        this.valorVendas = valorVendas;
        this.comissao = comissao;
    }

    public Double getValorVendas() {
        return valorVendas;
    }

    public void setValorVendas(Double valorVendas) {
        this.valorVendas = valorVendas;
    }

    public Double getComissao() {
        return comissao;
    }

    public void setComissao(Double comissao) {
        this.comissao = comissao;
    }
    public Double calcularSalario(){
        return (salarioBase + (valorVendas * comissao / 100)) * (1 - (imposto / 100));
    }
}
