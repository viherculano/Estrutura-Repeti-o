import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String usuario;
        String senha;

        System.out.print("Qual o seu usuário? --> ");
        usuario = sc.next();

        System.out.print("Qual a sua senha? --> ");
        senha = sc.next();

        if (usuario.equals("admin")) {

            if (senha.equals("fiap2026")) {
                System.out.println("Acesso liberado");
            } else {
                System.out.println("Senha incorreta");
            }

        } else {
            System.out.println("Usuário não encontrado");
        }
    }
}