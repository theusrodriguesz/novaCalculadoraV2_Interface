package math;

public class multiplicacion implements OperacionesSimples {

    @Override
    public float calcular(float multiplicado, float multiplicador ){
        float mult = multiplicador;
        float resultado = 0;
        if(mult == 0){
            mult=Math.abs(multiplicador);
        }

        for(int i = 0; i < mult; i++){
            resultado += multiplicado ;
        }
        return resultado;

    }
}
