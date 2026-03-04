package appestadistica;
public class Est {
    private double[] num;
    
    public Est(double[] dat){
        this.num = dat;
    }
    public double promedio(){
        double suma = 0;
        for(int i=0; i<num.length; i++){
            suma = suma + num[i];
        } return suma / num.length;
    }
    
    public double derivacion(){
        double prom = promedio();
        double sum = 0;
        for(int i=0; i<num.length; i++){
            sum = sum + Math.pow(num[i] - prom, 2);
        } return Math.sqrt(sum / (num.length - 1));
    }
}
