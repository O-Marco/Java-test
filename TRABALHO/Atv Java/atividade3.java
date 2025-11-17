import java.util.Scanner; //biblioteca, serve pra ler os dados que o úsuario digita.
public class atividade3 {
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in); //ler o que o usuário digitou.
        System.out.print("Digite seu nome: ");
        String nome = entrada.nextLine(); //guarda o nome.

        for (int i = 1; i <= 10; i++) {
            System.out.println(nome);
        }
        entrada.close();
    }
}