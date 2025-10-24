package SRC.Model;

import java.util.InputMismatchException;

import SRC.Model.Excepciones.ExcepcionSizeInvalido;
import SRC.Model.Excepciones.OperacionInvalida;
/**
 * Clase hija de productos que representa productos de prendas de vestir
 * @author Julian Moreno
 * @version 1.0
 */
public class ClothingProduct extends Productos {
    private String size;
    /**
     * Constructor de la clase ClothingProducto
     * @param id id del producto
     * @param nombre nombre del producto
     * @param precio precio del producto
     * @param unidades unidades del producto
     * @param size tamaño de la prenda
     * @throws ExcepcionSizeInvalido excepcion para el dato de size invalido
     * @throws InputMismatchException entrada invalida
     * @throws NullPointerException excepcion para dato nulo
     * @throws OperacionInvalida excepcion para operacion invalida
     */
    public ClothingProduct(String id, String nombre, double precio, int unidades, String size) throws ExcepcionSizeInvalido,InputMismatchException, NullPointerException,OperacionInvalida {
        super(id, nombre, precio, unidades);
        if (!size.equals("M")&&!size.equals("S")&&!size.equals("XL")&&!size.equals("L")) {
            throw new ExcepcionSizeInvalido("El tamaño tiene que ser M, S , L o XL");
        }
        this.size=size;
    }

    @Override
    public double calculateTotalPrice() {
        return getPrecio()*getUnidades();
    }
    
}
