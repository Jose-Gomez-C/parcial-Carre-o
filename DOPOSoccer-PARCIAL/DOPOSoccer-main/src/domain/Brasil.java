package domain;

public class Brasil extends Personaje {
    private static final double DANO_TIRO = 40;
    private static final double VELOCIDAD_TIRO = 950;

    @Override
    public String getNombre(){
        return "Brasil";
    }
    
    @Override
    public double getDanoTiro(){
        return DANO_TIRO;
    } 

    @Override
    public String getNombrePoder(){
        return "Balon Bomba";
    }
    
    @Override
    public Tiro crearTiroPoder(){
        return new TiroRecto(VELOCIDAD_TIRO);
    } 

    @Override
    public Efecto crearEfecto(){
        return new SinEfecto();
    } 
}
