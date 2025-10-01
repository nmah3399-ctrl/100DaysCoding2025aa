import java.util.Scanner;

public class Day24 {

    public static void main(String[] args) {
        //
        Scanner n = new Scanner(System.in);
        
        System.out.print("masukkan phi: ");
        double phi = n.nextDouble();
        
        System.out.print("masukkan r:  ");
        int r = n.nextInt();
        
        System.out.print("luas lingkarannya adalah: ");
        System.out.println(phi*r*r);
        
    }
    
}
