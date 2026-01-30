package LoopsIteration;
import static javax.swing.JOptionPane.showInputDialog;
import static javax.swing.JOptionPane.showMessageDialog;

public class SistemaEscolar {
    public static void main(String[] args) {
        
        showMessageDialog(null, "Exercício 22 está sendo processado...");

        // Recebimento dos dados via inputDialog
        String matricula = showInputDialog("Digite a Matrícula:");
        String nome = showInputDialog("Nome do Aluno:");
        int bimestre = Integer.parseInt(showInputDialog("Bimestre (1 a 4):"));
        double notaProva = Double.parseDouble(showInputDialog("Nota da Prova:"));
        double notaAtividade = Double.parseDouble(showInputDialog("Nota da Atividade:"));
        String disciplina = showInputDialog("Disciplina:");

        // Lógica de cálculo da Média baseada na Disciplina
        double media;
        if (disciplina.equalsIgnoreCase("Matemática")) {
            media = (notaProva * 0.7) + (notaAtividade * 0.3); // 70% e 30%
        } else if (disciplina.equalsIgnoreCase("Português")) {
            media = (notaProva * 0.6) + (notaAtividade * 0.4); // 60% e 40%
        } else {
            media = (notaProva * 0.5) + (notaAtividade * 0.5); // 50% e 50%
        }

        // Determinação da Situação do Aluno
        String situacao;
        if (media >= 7.0) {
            situacao = "APROVADO";
        } else if (media >= 3.0) {
            situacao = "EXAME FINAL";
        } else {
            situacao = "REPROVADO";
        }

        // Exibição do Quadro Resumo (Formatado com quebras de linha)
        String resumo = "--- RESUMO DO ALUNO ---\n" +
                        "Matrícula: " + matricula + "\n" +
                        "Nome: " + nome + "\n" +
                        "Disciplina: " + disciplina + " (" + bimestre + "º Bim)\n" +
                        "----------------------------\n" +
                        "Média Final: " + String.format("%.2f", media) + "\n" +
                        "Situação: " + situacao;

        showMessageDialog(null, resumo);
    }
}
