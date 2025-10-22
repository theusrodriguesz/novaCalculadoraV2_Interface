package math;

public class MatematicoVectorial implements OperacionesVectores{

    public Vectores suma(Vectores v1, Vectores v2 ){

        float resultadoC1 = v1.getComponente1() + v2.getComponente1();
        float resultadoC2 = v1.getComponente2() + v2.getComponente2();

        return new Vectores(resultadoC1, resultadoC2);
    }
    public Vectores resta(Vectores v1, Vectores v2) {

        float resultadoC1 = v1.getComponente1() - v2.getComponente1();
        float resultadoC2 = v1.getComponente2() - v2.getComponente2();

        return new Vectores(resultadoC1, resultadoC2);
    }
    public float productoEscalar(Vectores v1, Vectores v2) {
        float componente1 = v1.getComponente1() * v2.getComponente1();
        float componente2 = v1.getComponente2() * v2.getComponente2();

        return componente1 + componente2;
    }


}
