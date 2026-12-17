import java.util.Scanner;

public class CostoSpedizione {
    public static void main(String[] args) throws Exception {
    
        Scanner tastiera = new Scanner(System.in);

        int luogo;
        System.out.println("Inserire il Luogo come numero 1 per Italia e 2 per Europa: ");
        luogo = tastiera.nextInt();
        
        int costo = 0;

        if (luogo == 2 || luogo == 1) {
            
            int stato;
            System.out.println("Inserire lo stato del pacco 1 se è fragile e 0 se non lo è: ");
            stato = tastiera.nextInt();

            int peso;
            System.out.println("Inserire : ");
            peso = tastiera.nextInt();

            if (peso == 1) {
                
                if (peso >= 1000) {
                    
                    costo = costo + 3;
                } 
            }

            if (luogo == 1) {
                
                if (peso <= 1000) {

                    costo = costo + 5;

                } else if (peso <= 5000) {

                    costo = 8;

                } else {
                
                    costo = 12;
                }
            } else if (luogo == 2) {

                if (peso <= 1000) {
                    
                    costo = 9;

                } else if (peso <= 5000) {
                    
                    costo = 15;

                } else {

                    costo = 22;
                
                }
            }
        }
    }
}
