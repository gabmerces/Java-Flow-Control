package EstruturasCondicionais;

import static javax.swing.JOptionPane.showInputDialog;
import static javax.swing.JOptionPane.showMessageDialog;

public class CalculadoraOperacoes {
    public static void main(String[] args) {
        
        showMessageDialog(null, "Exercício 15 (Calculadora) sendo processado...");
        
        // 1. Receber variáveis X e Y (como String para depois converter)
        String inputX = showInputDialog("Digite o valor de X:");
        String inputY = showInputDialog("Digite o valor de Y:");
        
        // 2. Receber a Operação desejada
        String operacao = showInputDialog("Escolha a operação:\n(Soma, Subtração, Multiplicação ou Divisão)");

        // Validação para garantir que os campos não estão vazios
        if (inputX != null && inputY != null && operacao != null) {
            
            double x = Double.parseDouble(inputX); // Usamos double para aceitar números com vírgula
            double y = Double.parseDouble(inputY);
            double resultado = 0;
            boolean operacaoValida = true;

            // 3. Exibir o resultado de acordo com a Operação
            // Usamos .equalsIgnoreCase para aceitar "soma" ou "SOMA"
            if (operacao.equalsIgnoreCase("Soma")) {
                resultado = x + y;
            } 
            else if (operacao.equalsIgnoreCase("Subtração") || operacao.equalsIgnoreCase("Subtracao")) {
                resultado = x - y;
            } 
            else if (operacao.equalsIgnoreCase("Multiplicação") || operacao.equalsIgnoreCase("Multiplicacao")) {
                resultado = x * y;
            } 
            else if (operacao.equalsIgnoreCase("Divisão") || operacao.equalsIgnoreCase("Divisao")) {
                if (y != 0) {
                    resultado = x / y;
                } else {
                    showMessageDialog(null, "Erro: Divisão por zero não permitida!");
                    operacaoValida = false;
                }
            } 
            else {
                showMessageDialog(null, "Operação inválida!");
                operacaoValida = false;
            }

            // Se a operação for válida, exibe o resultado final
            if (operacaoValida) {
                showMessageDialog(null, "Resultado da " + operacao + ": " + resultado);
            }
        }
    }
}