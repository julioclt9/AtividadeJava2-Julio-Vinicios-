import java.util.Scanner;

public class PostoCombustivel {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final double precoGasolina = 2.50;
        final double precoAlcool = 1.90;

        System.out.print("Digite o tipo de combustível (A - álcool, G - gasolina): ");
        char tipo = scanner.next().toUpperCase().charAt(0);

        System.out.print("Digite o número de litros vendidos: ");
        double litros = scanner.nextDouble();

        double precoPorLitro = 0;
        double descontoPercentual = 0;

        if (tipo == 'A') {
            precoPorLitro = precoAlcool;

            if (litros <= 25) {
                descontoPercentual = 3.5;
            } else if (litros > 30) {
                descontoPercentual = 5.3;
            } else {
                descontoPercentual = 0;
            }
        } else if (tipo == 'G') {
            precoPorLitro = precoGasolina;

            if (litros <= 35) {
                descontoPercentual = 4.0;
            } else if (litros > 40) {
                descontoPercentual = 6.0;
            } else {
                descontoPercentual = 0;
            }
        } else {
            System.out.println("Tipo de combustível inválido.");
            scanner.close();
            return;
        }

        double precoTotal = litros * precoPorLitro;
        double valorDesconto = precoTotal * (descontoPercentual / 100);
        double precoFinal = precoTotal - valorDesconto;

        System.out.printf("Preço total sem desconto: R$ %.2f%n", precoTotal);
        System.out.printf("Desconto aplicado: %.2f%%%n", descontoPercentual);
        System.out.printf("Valor do desconto: R$ %.2f%n", valorDesconto);
        System.out.printf("Preço a pagar: R$ %.2f%n", precoFinal);

        scanner.close();
    }
}