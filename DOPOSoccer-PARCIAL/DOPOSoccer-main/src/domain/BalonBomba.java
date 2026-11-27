package domain;

public class BalonBomba implements Tiro{
    private double DURACION = 3;
    private double velocidad;

    public BalonBomba(double velocidad){
        this.velocidad = velocidad;
    }

    @Override 
    public void impulsar(Balon balon, int sentido){
        balon.aplicarImpulso(sentido * velocidad, 0);
    }

    @Override
    public String getDescripcion(){
        return "el balón queda armado y explota a los 3 segundos, dañando y empujando a los jugadores cercanos.";
    }
    
    @Override
    public double getFactorGravedad(){
        return 0;
    }

    public void Explosion(){
        if(DURACION == 0){
            
        }
    }

}
