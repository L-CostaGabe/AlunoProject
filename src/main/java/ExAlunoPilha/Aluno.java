public class Aluno {
    String nome;
    double[] notas = new double[5];

    public Aluno(String nome, double[] notas) {
        this.nome = nome;
        this.notas = notas;
    }

    public String toString() {
        double soma = 0;
        boolean todasAcima6 = true;
        String[] materias = { "Matemática", "Português", "Geografia", "História", "Ciências" };
        String notasMaterias = "";

        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
            if (notas[i] < 6)
                todasAcima6 = false;
            notasMaterias += materias[i] + ": " + notas[i] + " |";
        }
        double media = soma / 5;
        String situacao = (todasAcima6) ? "APROVADO" : (media >= 6 ? "RECUPERAÇÃO" : "REPROVADO");

        return "Nome: " + nome + "\n" +
                "Notas: " + notasMaterias + "\n" +
                "Média: " + String.format("%.2f", media) + " | Situação: " + situacao;
    }
}