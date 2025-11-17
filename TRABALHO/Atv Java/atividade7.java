import java.util.Scanner;
public class atividade7{
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
        int somaIdades = 0;

        for (int i = 1; i <= 20; i++) {//repete 20 vezes
            System.out.print("Digite a idade da " + i + "ª pessoa: ");
            int idade = entrada.nextInt(); //lê a idade
            somaIdades = somaIdades + idade; //soma na variável
        }

        // calcula a média (soma dividido pela quantidade de pessoas)
        double media = somaIdades / 20.0;
        System.out.println("A média das idades é: " + media);

        entrada.close();
    }
}
