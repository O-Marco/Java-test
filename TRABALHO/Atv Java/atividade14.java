import java.util.Scanner;
public class atividade14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int entre0e100 = 0;      //conta números entre 0 e 100
        int entre101e200 = 0;    //conta números entre 101 e 200
        int maioresQue200 = 0;   //conta números maiores que 200

        for (int i = 1; i <= 20; i++) {
            System.out.print("Digite o " + i + "º número: ");
            int numero = sc.nextInt();

            //qual faixa o número se encaixa.
            if (numero >= 0 && numero <= 100) {
                entre0e100++;
            } else if (numero >= 101 && numero <= 200) {
                entre101e200++;
            } else if (numero > 200) {
                maioresQue200++;
            }
        }
        //mostra os resultados.
        System.out.println("Números entre 0 e 100: " + entre0e100);
        System.out.println("Números entre 101 e 200: " + entre101e200);
        System.out.println("Números maiores que 200: " + maioresQue200);
        sc.close();
    }
}