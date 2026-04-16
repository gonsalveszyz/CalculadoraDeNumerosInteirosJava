import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
       Scanner leitura = new Scanner(System.in);
            System.out.println("Digite seu primeiro valor: ");
       int a = leitura.nextInt();
            System.out.println("Digite seu segundo valor: ");
       int b = leitura.nextInt();
        String soma = (" A soma destes valores e: ");
        String subtracao = (" A subtracao deste valores e: ");
        String multiplicacao = (" A multiplicacao deste valores e: ");
        String divisao = (" A divisao deste valores e: ");
            System.out.println(soma + (a+b));
            System.out.println(subtracao + (a-b));
            System.out.println(multiplicacao + (a*b));
            System.out.println(divisao + (a/b));

    }
}