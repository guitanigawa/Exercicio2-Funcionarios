public class Administrador extends Funcionario{
    private double salario_fixo;

    public Administrador(String nome, int matricula, double salario_fixo){
        super(nome, matricula);
        this.salario_fixo = salario_fixo;
    }

    /// Getters/Setters
    public double get_salario_fixo(){ return this.salario_fixo; }
    public void set_salario_fixo(double novo_salario_fixo){ this.salario_fixo = novo_salario_fixo; }

    /// Calcula salário anual
    @Override
    public double calcularSalarioAnual(){
        return this.salario_fixo * 12;
    }
}
