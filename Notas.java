package ExAlunoPilha;

import javax.swing.JOptionPane;

public class Notas {
    public static void main(String[] args) {
        String alunos = JOptionPane.showInputDialog("Quantos alunos deseja cadastrar?");
        if (alunos == null) return; // Caso o usuário cancele
        int n = Integer.parseInt(alunos);

        // 2. Instancia a Pilha com o tamanho informado
        Pilha pilhaAlunos = new Pilha(n);

        // 3. Alimentar a pilha (Push)
        for (int i = 0; i < n; i++) {
            String nome = JOptionPane.showInputDialog("Nome do aluno " + (i + 1) + ":");
            
            // Solicita as notas (pode ser uma por uma para facilitar)
            double n1 = Double.parseDouble(JOptionPane.showInputDialog("Nota de Matemática:"));
            double n2 = Double.parseDouble(JOptionPane.showInputDialog("Nota de Português:"));
            double n3 = Double.parseDouble(JOptionPane.showInputDialog("Nota de Geografia:"));
            double n4 = Double.parseDouble(JOptionPane.showInputDialog("Nota de História:"));
            double n5 = Double.parseDouble(JOptionPane.showInputDialog("Nota de Ciências:"));

            Aluno a = new Aluno(nome, n1, n2, n3, n4, n5);
            pilhaAlunos.push(a);
        }

        // 4. Ler a pilha (Pop) e montar a String de exibição
        String resultadoFinal = "--- RELATÓRIO FINAL DO SEMESTRE ---\n\n";
        
        while (!pilhaAlunos.isEmpty()) {
            Aluno alunoRemovido = (Aluno) pilhaAlunos.pop(); // Casting
            resultadoFinal += alunoRemovido.toString() + "\n";
        }

        // 5. Exibir tudo em uma única janela final
        JOptionPane.showMessageDialog(null, resultadoFinal);
    }
}