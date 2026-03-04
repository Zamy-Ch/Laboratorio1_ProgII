package appalgebra1;
public class Alg {
    //a)
    private double a, b, c;
    //b)
    public Alg(double a, double b, double c){
        this.a=a;
        this.b=b;
        this.c=c;
    }
    //c)
    public double getDiscriminante(){
        return b*b - 4 * a * c;
    }
    //d)
    public double getRaiz1(){
        double dis = getDiscriminante();
        if ( dis < 0){
            return 0;
        } return (-b + Math.sqrt(dis)) / (2*a);
    }
    public double getRaiz2(){
        double dis = getDiscriminante();
        if ( dis < 0){
            return 0;
        } return (-b - Math.sqrt(dis)) / (2*a);
    }
}
