package Aluno;

public class Aluno {
    private String nome;
    private double[] notasAlunos;

    public Aluno(String nome, int quantidadeDeNotas){
        this.nome = nome;
        this.notasAlunos = new double[quantidadeDeNotas];
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public double[] getNotasAlunos(){
        return notasAlunos;
    }

    public void setNotasAlunos(double[] notas) {
        this.notasAlunos = notas;
    }
}
