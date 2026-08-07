public abstract class Funcionario{
    private String nome;
    private int matricula;

    public Funcionario(String nome, int matricula){
        this.nome = nome;
        this.matricula = matricula;
    }

    /// Getters/Setters
    public String get_nome(){ return this.nome;}
    public void set_nome(String novo_nome){ this.nome = novo_nome; }

    public int get_matricula(){ return this.matricula;}
    public void set_matricula(int nova_matricula){ this.matricula = nova_matricula; }


    public abstract double calcularSalarioAnual();
}
