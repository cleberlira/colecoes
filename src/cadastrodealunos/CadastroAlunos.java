package cadastrodealunos;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CadastroAlunos {
    public static void main(String[] args) {

        // ---------------------------
        // Estruturas principais
        // ---------------------------
        List<Aluno> listaAlunos = new ArrayList<Aluno>();    // armazenamento principal
        Set<Integer> matriculas = new HashSet<Integer>();      // garante matrícula única
        Map<Integer, Aluno> mapaAlunos = new HashMap<Integer,Aluno>(); // busca rápida por matrícula

        // ---------------------------
        // Cadastro de alunos
        // ---------------------------
        cadastrarAluno(new Aluno("Ana", 1, 8.5), listaAlunos, matriculas, mapaAlunos);
        cadastrarAluno(new Aluno("Bruno", 2, 6.0), listaAlunos, matriculas, mapaAlunos);
        cadastrarAluno(new Aluno("Carlos", 3, 9.2), listaAlunos, matriculas, mapaAlunos);
        cadastrarAluno(new Aluno("Daniela", 4, 7.0), listaAlunos, matriculas, mapaAlunos);
        cadastrarAluno(new Aluno("Ana", 5, 5.5), listaAlunos, matriculas, mapaAlunos);

        // Tentativa de matrícula duplicada
        cadastrarAluno(new Aluno("Pedro", 3, 7.5), listaAlunos, matriculas, mapaAlunos);

        // ---------------------------
        // Consulta por matrícula
        // ---------------------------
        System.out.println("\n--- Consulta ---");
        int matriculaBusca = 2;
        if (mapaAlunos.containsKey(matriculaBusca)) {
            System.out.println("Aluno encontrado: " + mapaAlunos.get(matriculaBusca));
        } else {
            System.out.println("Matrícula " + matriculaBusca + " não encontrada.");
        }

        }
 // Método auxiliar para cadastro
    // ---------------------------
    static void cadastrarAluno(Aluno aluno, List<Aluno> lista,
                               Set<Integer> matriculas, Map<Integer, Aluno> mapa) {
        if (matriculas.contains(aluno.matricula)) {
            System.out.println("Erro: matrícula " + aluno.matricula + " já existe! Aluno não cadastrado.");
        } else {
            lista.add(aluno);
            matriculas.add(aluno.matricula);
            mapa.put(aluno.matricula, aluno);
            System.out.println("Aluno cadastrado: " + aluno);
        }
    }
} 