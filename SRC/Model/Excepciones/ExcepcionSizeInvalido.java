package SRC.Model.Excepciones;

public class ExcepcionSizeInvalido extends Exception {
    /**
     * Metoto para excepcion en especifico
     * @param mensaje mensaje personalizado
     */
    public ExcepcionSizeInvalido(String mensaje){
        super(mensaje);
    }
}
