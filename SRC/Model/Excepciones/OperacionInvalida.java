package SRC.Model.Excepciones;
/**
 * Clase para atrapar excepciones personalizadas de operacion invalidas
 * @author Julian Moreno
 * @version 1.0
 */
public class OperacionInvalida extends Exception {
    /**
     * Metoto para excepcion en especifico
     * @param mensaje mensaje personalizado
     */
    public OperacionInvalida(String mensaje){
        super(mensaje);
    }
}
