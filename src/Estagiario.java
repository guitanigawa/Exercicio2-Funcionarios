public class Estagiario extends Funcionario{
    private double bolsa;

    public Estagiario(String nome, int matricula, double bolsa){
        super(nome, matricula);
        this.bolsa = bolsa;
    }

    /// Getters/Setters
    public double get_bolsa(){ return this.bolsa; }
    public void set_bolsa(double nova_bolsa){ this.bolsa = nova_bolsa; }

    /// Calcula salário anual
    @Override
    public double calcularSalarioAnual(){
        return this.bolsa * 12;
    }
}