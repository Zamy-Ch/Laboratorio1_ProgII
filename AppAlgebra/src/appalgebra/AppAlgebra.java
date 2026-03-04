package appalgebra;
import java.util.Scanner;
public class AppAlgebra {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.println("a, b, c, d, e, f: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double d = sc.nextDouble();
        double e = sc.nextDouble();
        double f = sc.nextDouble();
        
        Algebra ecu=new Algebra(a,b,c,d,e,f);
        if(ecu.TieneSolucion()){
            System.out.println("X="+ecu.getX());
            System.out.println("Y="+ecu.getY());
        }else{
            System.out.println("No tiene solucion");
        }
    }
    
}
