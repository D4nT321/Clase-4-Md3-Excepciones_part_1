package demo_clase_4;

public class DivisionInvalidaException extends RuntimeException { 
// Es Unchecked exception no avisa  del error en tiempo de compilacion
// porque extiende de RuntimeException, entonces debemos manejarla en tiempo de ejecucion

    public DivisionInvalidaException(String mensaje) {
        super(mensaje);
    }
    
}
