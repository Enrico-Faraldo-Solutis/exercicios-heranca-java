public class Operario extends Empregado{
    protected Double valorProducao;
    protected Double comissao;

    public Operario() {
    }

    public Operario(Double valorProducao, Double comissao) {
        this.valorProducao = valorProducao;
        this.comissao = comissao;
    }

    public Operario(Integer codigoSetor, Double salarioBase, Double imposto, Double valorProducao, Double comissao) {
        super(codigoSetor, salarioBase, imposto);
        this.valorProducao = valorProducao;
        this.comissao = comissao;
    }

    public Operario(String nome, String endereco, String telefone, Integer codigoSetor, Double salarioBase, Double imposto, Double valorProducao, Double comissao) {
        super(nome, endereco, telefone, codigoSetor, salarioBase, imposto);
        this.valorProducao = valorProducao;
        this.comissao = comissao;
    }

    public Operario(String nome, String telefone, Integer codigoSetor, Double salarioBase, Double imposto, Double valorProducao, Double comissao) {
        super(nome, telefone, codigoSetor, salarioBase, imposto);
        this.valorProducao = valorProducao;
        this.comissao = comissao;
    }

    public Double getValorProducao() {
        return valorProducao;
    }

    public void setValorProducao(Double valorProducao) {
        this.valorProducao = valorProducao;
    }

    public Double getComissao() {
        return comissao;
    }

    public void setComissao(Double comissao) {
        this.comissao = comissao;
    }

    public Double calcularSalario(){
        return (salarioBase + (valorProducao * comissao / 100)) * (1 - (imposto / 100));
    }
}
