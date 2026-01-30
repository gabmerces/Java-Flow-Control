package LoopsIteration;

import static javax.swing.JOptionPane.showInputDialog;
import static javax.swing.JOptionPane.showMessageDialog;

public class CalculoFatorial {
    public static void main(String[] args) {
        
        showMessageDialog(null, "Exercício 21 está sendo processado...");
        
        // 1. Receber um Número inteiro e positivo
        String input = showInputDialog("Calcular o fatorial de:");
        
        if (input != null && !input.isEmpty()) {
            int n = Integer.parseInt(input);
            
            // Usamos 'long' porque o fatorial cresce muito rápido e estoura o 'int'
            long fatorial = 1; 

            // 2. Exibir o Fatorial de Número
            // O loop multiplica: 1 * 2 * 3... até chegar em n
            for (int i = 1; i <= n; i++) {
                fatorial *= i; // É o mesmo que: fatorial = fatorial * i;
            }
            
            showMessageDialog(null, "O Fatorial de " + n + " é: " + fatorial);
        }
    }
}