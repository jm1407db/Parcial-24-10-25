package SRC.Model;

import java.util.InputMismatchException;

import SRC.Model.Excepciones.OperacionInvalida;
/**
 * Clase hija de productos que representa los productos de comida
 * @author Julian Moreno
 * @version 1.0
 */
public class FoodProduct extends Productos{
    /**
     * Constructor de la clase foodproduct
     * @param id id del productos
     * @param nombre nombre del productos
     * @param precio precio del producto
     * @param unidades unidades del producto
     * @throws InputMismatchException excepcion de entrada incalida
     * @throws NullPointerException excepcion de dato nulo
     * @throws OperacionInvalida excepcion de operacion invalida
     */
    public FoodProduct(String id, String nombre, double precio, int unidades)throws InputMismatchException, NullPointerException,OperacionInvalida {
        super(id, nombre, precio, unidades);
    }
    /**
     * Metoto para calcular el precio del producto
     * @return el precio total del producto con descuentos
     */
    @Override
    public double calculateTotalPrice() {
        return (precio*unidades)*0.9;
    }
    
}
