package EstruturasCondicionais;

import static javax.swing.JOptionPane.showInputDialog;
import static javax.swing.JOptionPane.showMessageDialog;

public class VerificaMaiorDeTres {
    public static void main(String[] args) {
        
        showMessageDialog(null, "Exercício 14: Verificando o maior de 3 números...");
        
        // 1. Receber três números inteiros como String
        String s1 = showInputDialog("Digite o primeiro número:");
        String s2 = showInputDialog("Digite o segundo número:");
        String s3 = showInputDialog("Digite o terceiro número:");
        
        // Validação para garantir que nada esteja vazio
        if (s1 != null && s2 != null && s3 != null) {
            
            // Converte as Strings para inteiros para comparação matemática
            int n1 = Integer.parseInt(s1);
            int n2 = Integer.parseInt(s2);
            int n3 = Integer.parseInt(s3);
            
            int maior;

            /* * Lógica para encontrar o maior entre três números diferentes:
             * Comparamos o primeiro com os outros dois, depois o segundo com o terceiro.
             */
            if (n1 > n2 && n1 > n3) {
                // Se n1 for maior que n2 E maior que n3
                maior = n1;
            } else if (n2 > n3) {
                // Se o de cima for falso, testamos se n2 é maior que n3
                maior = n2;
            } else {
                // Se nenhuma das anteriores for verdade, o n3 é o maior
                maior = n3;
            }

            // Exibe o resultado final
            showMessageDialog(null, "Entre " + n1 + ", " + n2 + " e " + n3 + ",\nO MAIOR número é: " + maior);
        }
    }
}