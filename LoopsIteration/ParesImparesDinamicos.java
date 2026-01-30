package LoopsIteration;

import static javax.swing.JOptionPane.showInputDialog;
import static javax.swing.JOptionPane.showMessageDialog;

public class ParesImparesDinamicos {
    public static void main(String[] args) {
        
        showMessageDialog(null, "Exercício 20 está sendo processado...");
        
        // 1. Receber um Número inteiro e positivo
        String input = showInputDialog("Digite um número limite para a sequência:");
        
        if (input != null && !input.isEmpty()) {
            int numero = Integer.parseInt(input);
            
            // 2. Exibir os números ímpares menores que Número (em ordem CRESCENTE)
            String impares = "Ímpares até " + numero + " (Crescente):\n";
            for (int i = 1; i < numero; i += 2) {
                impares += i + " ";
            }

            // 3. Exibir os números pares menores que Número (em ordem DECRESCENTE)
            String pares = "\n\nPares de " + numero + " até 0 (Decrescente):\n";
            
            /* * Lógica Decrescente:
             * Começamos o 'i' no valor do 'numero' digitado.
             * A condição é enquanto 'i' for maior ou igual a zero (i >= 0).
             * Usamos 'i--' para subtrair 1 a cada volta do laço.
             */
            for (int i = numero; i >= 0; i--) {
                // Verificamos se o número atual do loop é par usando o operador de resto (%)
                if (i % 2 == 0) {
                    pares += i + " ";
                }
            }

            // Exibe o quadro com as duas lógicas aplicadas
            showMessageDialog(null, impares + pares);
        }
    }
}

