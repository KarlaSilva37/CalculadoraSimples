package programa;

import javax.swing.JOptionPane;
import java.util.Locale;

public class Calculadora {
    public static void main(String[] args) {

        double resultado;

        Locale.setDefault(Locale.US);

        Operacao operacao = new Operacao();

        int escolha = Integer.parseInt(JOptionPane.showInputDialog(null, "Escolha o número da operação matemática você deseja " +
                "fazer:" + "\n" + "1. Soma" + "\n" + "2. Subtração" + "\n" + "3. Multiplicação" + "\n" + "4. Divisão"));


        switch (escolha) {

            // Soma
            case 1:
                resultado = operacao.Soma();
                JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
                break;
            // Subtracao
            case 2:
                resultado = operacao.Subtracao();
                JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
                break;
            // Multiplicacao
            case 3:
                resultado = operacao.Multiplicacao();
                JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
                break;
            // Divisao
            case 4:
                resultado = operacao.Divisao();
                //Verifica se o resultado é válido antes de exibir
                if (!Double.isNaN(resultado)){
                    JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
            }
            break;
        }

    }
}
