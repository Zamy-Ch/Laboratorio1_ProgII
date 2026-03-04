package appcronometro;
public class Cronometro {
    //a)
    private long inicia;
    private long finaliza;
    //b) Constructor
    public Cronometro(){
        this.inicia = System.currentTimeMillis();
    }
    //c)
    public void inicia(){
        this.inicia = System.currentTimeMillis();
    }
    //d)
    public void detener(){
        this.finaliza = System.currentTimeMillis();
    }
    //e)
    public long LapsodeTiempo(){
        return finaliza - inicia;
    }
    
    public long getInicia(){
        return inicia;
    }
    public long getFinaliza(){
        return finaliza;
    }
}
