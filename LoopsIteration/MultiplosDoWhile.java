package LoopsIteration;

import static javax.swing.JOptionPane.showInputDialog;
import static javax.swing.JOptionPane.showMessageDialog;

public class MultiplosDoWhile {
    public static void main(String[] args) {
        
        // Mensagem de início padrão
        showMessageDialog(null, "Exercício 18 está sendo processado...");
        
        // 1. Receber um Número inteiro e positivo
        String input = showInputDialog("Digite um número inteiro e positivo:");
        
        if (input != null && !input.isEmpty()) {
            int numero = Integer.parseInt(input);
            
            // Variáveis de controle
            int contador = 1; 
            String resultado = "Os 5 primeiros múltiplos de " + numero + " são:\n";

            /* * 2. Exibir os 5 primeiros múltiplos de Número
             * No DO...WHILE, o bloco de código executa PRIMEIRO e 
             * a condição (contador <= 5) é testada apenas no FINAL.
             */
            do {
                int multiplo = numero * contador;
                resultado += contador + "º múltiplo: " + multiplo + "\n";
                
                // Incremento do contador
                contador++; 
                
            } while (contador <= 5); // O ponto e vírgula é obrigatório aqui no final

            // Exibe a lista final
            showMessageDialog(null, resultado);
        }
    }
}