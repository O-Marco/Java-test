public class Soma {

    public int somar(int a, int b) {
        return a + b;
    }

    public int somar(int a) {
        return somar(a, 5);
    }

    public static void main(String[] args) {
       
        Soma s = new Soma();
       System.out.println(s.somar(3));
    }
}