package domain;

/**
 * Corea del Sur. Su poder, el Aura Azul, sale recto y muy rápido, y empuja al rival hacia su propio
 * arco.
 */
public class Corea extends Personaje{
    private static final double DANO_TIRO = 40;
    private static final double TIRO_VX = 850;
    private static final double TIRO_VY = 550;

    @Override
    public String getNombre(){
        return "Corea del Sur";
    }

    @Override
    public double getDanoTiro(){
        return DANO_TIRO;
    }

    @Override
    public String getNombrePoder(){
        return "Aura Azul";
    }

    @Override
    public Tiro crearTiroPoder(){
        return new TiroParabolico(TIRO_VY, TIRO_VX);
    }

    @Override
    public Efecto crearEfecto(){
        return new Empuje();
    }
}
