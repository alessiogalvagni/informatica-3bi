import java.util.Scanner;

public class TabellinaDelNumero {
    public static void main(String[] args) throws Exception {
        
        Scanner tastiera = new Scanner(System.in);

        int numero;
        
        System.out.println("Inserire il numero: ");
        numero = tastiera.nextInt();
        

        for (int i = 1; i<=10; i++) {
            
            System.out.println();
            System.out.println(numero +" X "+ i +" = "+ (numero*i));
        }
        
        System.out.print("Al contrario: ");

        for (int j = 10; j>=1; j--) {
            
            System.out.print( (numero*j) + ("7 "));
        }
    }
}
