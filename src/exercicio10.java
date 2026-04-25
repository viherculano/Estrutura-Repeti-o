import java.util.Scanner;

public class exercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int categoria;
        double pedagio;
        pedagio = 0;

        System.out.print("Qual a categoria do seu veículo? --> ");
        categoria = sc.nextInt();

        if (categoria == 1) {
            pedagio = 4.50;
        }
        else if (categoria == 2) {
            pedagio = 9;
        }
        else if (categoria == 3) {
            pedagio = 13.50;
        }
        else if (categoria == 4) {
            pedagio = 18;
        }
        else if (categoria == 5) {
            pedagio = 27;
        }
        else {
            System.out.println("Categoria Inválida");
        }

        System.out.println("O valor do pedágio é de --> R$ " + pedagio);

    }
}
