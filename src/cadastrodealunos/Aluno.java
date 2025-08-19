package cadastrodealunos;


public class Aluno {
    String nome;
    int matricula;
    double nota;

    public Aluno(String nome, int matricula, double nota) {
        this.nome = nome;
        this.matricula = matricula;
        this.nota = nota;
    }

    @Override
    public String toString() {
        return nome + " (matrícula é " + matricula + ", nota é " + nota + ")";
    }
}
