package appalgebra1;
import java.util.Scanner;
public class AppAlgebra1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.println("a,b,c: ");
        double a=sc.nextDouble();
        double b=sc.nextDouble();
        double c=sc.nextDouble();
        
        Alg ecu=new Alg(a,b,c);
        double disc = ecu.getDiscriminante();
        
        if(disc > 0){
            double raiz1=ecu.getRaiz1();
            double raiz2=ecu.getRaiz2();
            System.out.println("Tiene dos Raices:"+raiz1+" y "+raiz2);
        }else if(disc ==0){
            double raiz=ecu.getRaiz1();
            System.out.println("La unica raiz:"+raiz);
        }else{
            System.out.println("No tienen raices");
        }
    }
    
}
