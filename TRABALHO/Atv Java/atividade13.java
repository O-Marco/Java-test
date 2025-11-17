import java.util.Scanner;
public class atividade13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contador = 0; //conta quantos números estão entre 0 e 100

        for (int i = 1; i <= 20; i++) {
            System.out.print("Digite o " + i + "º número: ");
            int numero = sc.nextInt();

            //verifica se o número está entre 0 e 100
            if (numero >= 0 && numero <= 100) {
                contador++;
            }
        }
        System.out.println("Quantidade de números entre 0 e 100: " + contador);
        sc.close();
    }
}