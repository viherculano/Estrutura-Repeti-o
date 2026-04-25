import java.util.Scanner;

public class exercicio09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double salarioatual;
        double aumento;
        String cargo;
        int anos;
        double salarionovo;
        double diferenca;

        System.out.print("Qual é o seu salário atual? --> ");
        salarioatual = sc.nextDouble();
        System.out.print("Qual o seu cargo atual? --> ");
        cargo = sc.next();
        System.out.print("Quantos anos de serviço? --> ");
        anos = sc.nextInt();

        if (cargo.equalsIgnoreCase("gerente")) {
            if (anos >= 5) {
                aumento = 0.10;
            }
            else if (anos >= 3 && anos <5) {
                aumento = 0.09;
            }
            else {
                aumento = 0.08;
            }


        }

        else if (cargo.equalsIgnoreCase("engenheiro")) {
            if (anos >= 5) {
                aumento = 0.11;
            }
            else if (anos >= 3 && anos < 5) {
                aumento = 0.10;
            }
            else {
                aumento = 0.09;
            }
        }

        else if (cargo.equalsIgnoreCase("Tecnico")) {
            if (anos >= 5) {
                aumento = 0.12;
            }
            else if (anos >= 3 && anos < 5) {
                aumento = 0.11;
            }
            else {
                aumento = 0.10;
            }
        }
        else {
            aumento = 0.05;
        }

        salarionovo = salarioatual + (salarioatual * aumento);
        diferenca = salarionovo - salarioatual;

        System.out.println("O seu antigo salário era --> R$ " + salarioatual);
        System.out.println("O seu novo salário é --> R$ " + salarionovo);
        System.out.println("A diferença entre os salários é de --> R$ " + diferenca);




    }
}
