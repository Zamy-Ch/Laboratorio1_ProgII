package appcronometro;
import java.util.Random;
public class AppCronometro {
    public static void main(String[] args) {
        Cronometro cr=new Cronometro();
        cr.inicia();
        
        Random rand = new Random();
        int min=1;
        int max=100000;
        
       int []arr=new int [100000];
       
       for(int i=0; i<100000; i++){
           int randomNum=rand.nextInt((max - min) + 1)+min;
           arr[i]=randomNum;
       }
       for(int i=0; i<=100; i++){
           System.out.println(arr[i]);
       }
       
       int n = arr.length;
       //ordenacion
       for (int i=0; i < n-1;  i++){
            int minx =i;
            for (int j=i + 1; j<n; j++){
                if(arr[j] < arr[minx]){
                    minx =j;
                }
            }
            int temp = arr[minx];
            arr[minx]=arr[i];
            arr[i] = temp;
        }
        System.out.println("Despues");
       for(int i=0; i<=100; i++){
           System.out.println(arr[i]);
       }
       
       cr.detener();
        System.out.println("Lapso de Tiempo: "+cr.LapsodeTiempo()+" Milisegundos");
    }
}
