import java.util.Scanner;

public class FolhaPagamento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor da sua hora trabalhada: R$ ");
        double valorHora = scanner.nextDouble();

        System.out.print("Digite a quantidade de horas trabalhadas no mês: ");
        int horasTrabalhadas = scanner.nextInt();

        double salarioBruto = valorHora * horasTrabalhadas;

        double descontoIR = 0;
        if (salarioBruto <= 1518) {
            descontoIR = 0;
        } else if (salarioBruto <= 2700) {
            descontoIR = salarioBruto * 0.05;
        } else if (salarioBruto <= 3400) {
            descontoIR = salarioBruto * 0.10;
        } else if (salarioBruto > 4000) {
            descontoIR = salarioBruto * 0.20;
        } else {
            descontoIR = salarioBruto * 0.10;
        }

        double descontoINSS = salarioBruto * 0.10;

        double valorFGTS = salarioBruto * 0.11;

        double salarioLiquido = salarioBruto - descontoIR - descontoINSS;

        System.out.printf("Salário Bruto: R$ %.2f%n", salarioBruto);
        System.out.printf("(-) IR: R$ %.2f%n", descontoIR);
        System.out.printf("(-) INSS: R$ %.2f%n", descontoINSS);
        System.out.printf("FGTS (11%%): R$ %.2f%n", valorFGTS);
        System.out.printf("Salário Líquido: R$ %.2f%n", salarioLiquido);

        scanner.close();
    }
}