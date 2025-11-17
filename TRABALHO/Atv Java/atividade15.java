import java.util.Scanner;
public class atividade15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int soma = 0; //acumular a soma.
        int numero;   //ler o número.

        System.out.println("Digite números para somar. Digite um número negativo para encerrar.");

        //laço que continua enquanto o número for positivo ou zero.
        while (true) {//while(true) porque não sei quantos números o usuário vai digitar.
            System.out.print("Digite um número: ");
            numero = sc.nextInt();

            if (numero < 0) { //se for negativo, encerra.
                break;
            }
            soma += numero; //soma o número digitado.
        }
        System.out.println("A soma dos números digitados é: " + soma);
        sc.close();
    }
}
