package EstruturasCondicionais;

import static javax.swing.JOptionPane.showInputDialog;
import static javax.swing.JOptionPane.showMessageDialog;

public class VerificaIgualdade {
    public static void main(String[] args) {
        
        // Mensagem inicial de processamento
        showMessageDialog(null, "Exercício 13A00 (Comparação) sendo processado...");
        
        // 1 e 2. Definir e Receber as variáveis Numero1 e Numero2 como String
        String Numero1 = showInputDialog("Digite o primeiro número (Numero1):");
        String Numero2 = showInputDialog("Digite o segundo número (Numero2):");
        
        // Validação básica para evitar erro caso o usuário cancele
        if (Numero1 != null && Numero2 != null) {
            
            // 3. Verificar se Numero1 e Numero2 são iguais ou diferentes
            // Usamos .equals() porque estamos comparando o CONTEÚDO das Strings
            if (Numero1.equals(Numero2)) {
                // Se o texto digitado em ambos for idêntico
                showMessageDialog(null, "Os números são IGUAIS.");
            } else {
                // Se houver qualquer diferença entre os textos
                showMessageDialog(null, "Os números são DIFERENTES.");
            }
        }
    }
}
