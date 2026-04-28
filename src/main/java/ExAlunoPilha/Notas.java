
import javax.swing.JOptionPane;

public class Notas {
    public static void main(String[] args) {
        String alunos = JOptionPane.showInputDialog("Quantos alunos deseja cadastrar?");
        if (alunos == null)
            return;

        int n = Integer.parseInt(alunos);
        Pilha pilhaAlunos = new Pilha(n);


        for (int i = 0; i < n; i++) {
            String nome = JOptionPane.showInputDialog("Nome do aluno " + (i + 1) + ":");

            String[] materias = { "Matemática", "Português", "Geografia", "História", "Ciências" };
            double[] notas = new double[materias.length];

           
            for (int j = 0; j < materias.length; j++) {
                notas[j] = Double.parseDouble(
                        JOptionPane.showInputDialog("Nota de " + materias[j] + ":"));
            }

          
            Aluno a = new Aluno(nome, notas);
            pilhaAlunos.push(a);
        }

        
        String resultadoFinal = "--- RELATÓRIO FINAL DO SEMESTRE ---\n\n";

        while (!pilhaAlunos.isEmpty()) {
            Aluno alunoRemovido = (Aluno) pilhaAlunos.pop(); 
            resultadoFinal += alunoRemovido.toString() + "\n";
        }

        JOptionPane.showMessageDialog(null, resultadoFinal);
    }
}