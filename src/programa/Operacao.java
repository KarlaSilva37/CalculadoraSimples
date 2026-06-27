package programa;

import javax.swing.JOptionPane;

public class Operacao {

    double soma;
    double subtracao;
    double multiplicacao;
    double divisao;

    public double Soma() {

        double n1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o primeiro número: "));
        double n2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o segundo número: "));
        return soma = n1 + n2;
    }

    public double Subtracao() {

        double n1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o primeiro número: "));
        double n2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o segundo número: "));
        return subtracao = n1 - n2;
    }

    public double Multiplicacao() {

        double n1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o primeiro número: "));
        double n2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o segundo número: "));
        return multiplicacao = n1 * n2;
    }

    public double Divisao() {

        double n1 = Double.parseDouble(JOptionPane.showInputDialog("Digite o primeiro número: "));
        double n2 = Double.parseDouble(JOptionPane.showInputDialog("Digite o segundo número: "));
        if (n2 == 0) {
            JOptionPane.showMessageDialog(null, "Não existe divisão por zero!");
            return Double.NaN; // Retorna um double que não é um número
        }

        return divisao = n1 / n2;

    }
}

