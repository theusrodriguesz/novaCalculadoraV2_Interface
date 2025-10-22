package math;

public class Division implements OperacionesSimples {
    @Override
    public float calcular(float dividendo, float divisor ){

        int cociente = 0;
        float resultado = dividendo;

        if (divisor == 0) {
            throw new ArithmeticException("No se puede dividir por cero");
        }

        while (resultado >= divisor) {
            resultado -= divisor;
            cociente++;
        }
        return cociente;
    }
}
