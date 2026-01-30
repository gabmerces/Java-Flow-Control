package LoopsIteration;

import static javax.swing.JOptionPane.showInputDialog;
import static javax.swing.JOptionPane.showMessageDialog;

public class MultiplosWhile {
    public static void main(String[] args) {
        
        // Mensagem de início padrão do seu portfólio
        showMessageDialog(null, "Exercício 17 está sendo processado...");
        
        // 1. Receber um Número inteiro e positivo
        String input = showInputDialog("Digite um número inteiro e positivo:");
        
        if (input != null && !input.isEmpty()) {
            int numero = Integer.parseInt(input);
            
            int contador = 1; 
            String resultado = "Os 5 primeiros múltiplos de " + numero + " são:\n";

            /* * 2. Exibir os 5 primeiros múltiplos de Número
             * O WHILE testa a condição antes de executar. 
             * Ele vai rodar enquanto o contador for menor ou igual a 5.
             */
            while (contador <= 5) {
                int multiplo = numero * contador;
                resultado += contador + "º múltiplo: " + multiplo + "\n";
                
                // IMPORTANTE: Incrementa o contador para não ficar em loop infinito
                contador++; 
            }

            // Exibe a lista final de múltiplos
            showMessageDialog(null, resultado);
        }
    }
}