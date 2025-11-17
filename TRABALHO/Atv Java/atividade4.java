import java.util.Scanner;
public class atividade4{
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in); //biblioteca para ler dados do usuário
        
        System.out.print("Digite seu nome: ");
        String nome = entrada.nextLine(); //guarda o nome digitado
        
        System.out.print("Digite um número: ");
        int n = entrada.nextInt(); //guarda o número digitado
        
        for (int i = 1; i <= n; i++) {
            System.out.println(nome);
        }
        entrada.close();
    }
}