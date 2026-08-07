public class Desenvolvedor extends Funcionario{
    private double salario_base;
    private double bonus;

    public Desenvolvedor(String nome, int matricula, double salario_base, double bonus){
        super(nome, matricula);

        this.salario_base = salario_base;
        this.bonus = bonus;
    }

    /// Getters/Setters
    public double get_salario_base(){ return this.salario_base; }
    public void set_salario_base(double novo_salario_base){  this.salario_base = novo_salario_base; }

    public double get_bonus(){ return this.bonus; }
    public void set_bonus(double novo_bonus){ this.bonus = novo_bonus; }

    /// Calcula salário anual
    @Override
    public double calcularSalarioAnual(){
        return (this.salario_base + this.bonus) * 12;
    }
}