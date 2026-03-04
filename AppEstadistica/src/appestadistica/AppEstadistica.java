package appestadistica;
import java.util.Scanner;
public class AppEstadistica {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double [] dat=new double [10];
        
        System.out.println("Ingresar 10 numeros:");
        for(int i=0; i< 10; i++){
            dat[i]=sc.nextDouble();
        }
        
        //Estructurado
        double promM = 0;
        for(int i=0; i<dat.length; i++){
            promM = promM + dat[i];
        } promM = promM / dat.length;
        
        double sumdev = 0;
        for(int i=0; i<dat.length; i++){
            sumdev = sumdev + Math.pow(dat[i] - promM, 2);
        } double devM = Math.sqrt(sumdev / (dat.length - 1));
        
        System.out.println("--- ESTRUCTURADO ---");
        System.out.println("Promedio:"+promM);
        System.out.println("Derivado:"+devM);
        
        //OPP
        Est est=new Est(dat);
        
        System.out.println("---OPP---");
        System.out.println("Promedio:"+est.promedio());
        System.out.println("Derivada:"+est.derivacion());
    }
    
}