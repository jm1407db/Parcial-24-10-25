package SRC.Model.Excepciones;


public class ExcepcionGarantiaInvalida extends Exception {
    /**
     * Metoto para excepcion en especifico
     * @param mensaje mensaje personalizado
     */
    public ExcepcionGarantiaInvalida(String mensaje){
        super(mensaje);
    }
    
}