package SelecaoMultipla;

import static javax.swing.JOptionPane.showInputDialog;
import static javax.swing.JOptionPane.showMessageDialog;

public class VerificaMes {
    public static void main(String[] args) {
        
        // Mensagem de início de processamento padrão
        showMessageDialog(null, "Exercício 16 está sendo processado...");
        
        // 1. Receber o Número do Mês como String
        String input = showInputDialog("Digite o número correspondente ao mês (1 a 12):");
        
        // Validação simples para evitar erros se o campo estiver vazio
        if (input != null && !input.isEmpty()) {
            
            // Converte a entrada para um número inteiro
            int numMes = Integer.parseInt(input);
            String mesExtenso;

            /* * 2 e 3. Estrutura SWITCH para converter o número no nome do mês.
             * O switch "salta" diretamente para o caso correto, sendo muito rápido.
             */
            switch (numMes) {
                case 1:  mesExtenso = "Janeiro";   break;
                case 2:  mesExtenso = "Fevereiro"; break;
                case 3:  mesExtenso = "Março";     break;
                case 4:  mesExtenso = "Abril";     break;
                case 5:  mesExtenso = "Maio";      break;
                case 6:  mesExtenso = "Junho";     break;
                case 7:  mesExtenso = "Julho";     break;
                case 8:  mesExtenso = "Agosto";    break;
                case 9:  mesExtenso = "Setembro";  break;
                case 10: mesExtenso = "Outubro";   break;
                case 11: mesExtenso = "Novembro";  break;
                case 12: mesExtenso = "Dezembro";  break;
                default: 
                    // O default é executado se o número não for de 1 a 12
                    mesExtenso = "Mês Inválido!";
                    break;
            }

            // Exibição do resultado final
            showMessageDialog(null, "O número " + numMes + " corresponde a: " + mesExtenso);
        }
    }
}
