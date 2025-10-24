package SRC.Model;

import java.util.InputMismatchException;

import SRC.Model.Excepciones.OperacionInvalida; 
/**
 * Clase abstracta base para la generacion de los diferentes productos
 * @author Julian Moreno
 * @version 1.0
 */
public abstract class Productos {
    protected String id;
    protected String nombre;
    protected double precio;
    protected int unidades;
    /**
     * Constructor de la calse productos
     * @param id id del productos
     * @param nombre nombre del productos
     * @param precio precio del producto
     * @param unidades unidades del producto
     * @throws InputMismatchException excepcion de entrada incalida
     * @throws NullPointerException excepcion de dato nulo
     * @throws OperacionInvalida excepcion de operacion invalida
     */
    public  Productos(String id, String nombre, double precio, int unidades)throws InputMismatchException,NullPointerException,OperacionInvalida {
        if (id==null||nombre==null||id.trim().isEmpty()) {
            throw new NullPointerException("El valor de nombre o de id no puede estar vacio o se nulo");
        }
        if (precio<=0) {
            throw new NullPointerException("El precio de un productos debeser mayor a 0  no puede ser cero o negativo");
        }
        if (unidades<0) {
            throw new NullPointerException("las unidades del producto no pueden ser negativas");
        }
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.unidades = unidades;
    }
    public abstract double calculateTotalPrice();
    public void showInfo(){
        System.out.println("La informacion del producto es: Nombre:"+nombre+"|Precio:"+precio+"| Cantidad:"+unidades);
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public int getUnidades() {
        return unidades;
    }
    public void setUnidades(int unidades)throws OperacionInvalida {
        if (unidades<=0) {
            throw new OperacionInvalida("La cantidad no puede ser negativa o 0");
        }
        this.unidades = unidades;
    }
    
}

