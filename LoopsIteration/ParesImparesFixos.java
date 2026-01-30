package LoopsIteration;

import static javax.swing.JOptionPane.showMessageDialog;

public class ParesImparesFixos {
    public static void main(String[] args) {
        
        showMessageDialog(null, "Exercício 19: Pares e Ímpares menores que 15");

        // 1. Ímpares (Crescente): 1, 3, 5...
        String impares = "Ímpares (< 15):\n";
        for (int i = 1; i < 15; i += 2) {
            impares += i + " ";
        }

        // 2. Pares (Crescente): 0, 2, 4...
        String pares = "\n\nPares (< 15):\n";
        for (int i = 0; i < 15; i += 2) {
            // O i += 2 faz o 'pulo' automático sem precisar de IF
            pares += i + " ";
        }

        showMessageDialog(null, impares + pares);
    }
}