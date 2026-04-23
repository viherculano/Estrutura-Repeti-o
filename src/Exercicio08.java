import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double salariobruto;
        double aliquota;
        double imposto;
        double salarioliquido;

        System.out.print("Digite o salário bruto --> ");
        salariobruto = sc.nextDouble();

        if (salariobruto <= 2112.00) {
            aliquota = 0; // Isento
        } else if (salariobruto <= 2826.65) {
            aliquota = 7.5;
        } else if (salariobruto <= 3751.05) {
            aliquota = 15;
        } else if (salariobruto <= 4664.68) {
            aliquota = 22.5;
        } else {
            aliquota = 27.5;
        }

        imposto = salariobruto * (aliquota / 100);
        salarioliquido = salariobruto - imposto;

        System.out.println("Salário Bruto: R$ " + salariobruto);
        System.out.println("Alíquota Aplicada: " + aliquota + "%");
        System.out.println("Valor do Imposto: R$ " + imposto);
        System.out.println("Salário Líquido: R$ " + salarioliquido);

    }
}

