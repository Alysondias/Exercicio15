import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        System.out.println("Digite um numero inteiro: ");
        numero = sc.nextInt();
        
        if (numero % 2 == 0){
            System.out.println("O numero " + numero + " é multiplo de 2.");
        }else{
            System.out.println("O numero " + numero + " NAO é multiplo de 2.");
        }
        
    }
}
