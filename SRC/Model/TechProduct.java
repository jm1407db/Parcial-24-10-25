
package SRC.Model;

import java.util.InputMismatchException;

import SRC.Model.Excepciones.ExcepcionGarantiaInvalida;
import SRC.Model.Excepciones.OperacionInvalida;

public class TechProduct extends Productos{
    int mesesGarantia;
    public TechProduct(String id, String nombre, double precio, int unidades,int mesesGarantia) throws ExcepcionGarantiaInvalida, InputMismatchException, NullPointerException,OperacionInvalida {
        super(id, nombre, precio, unidades);
        if (mesesGarantia<=0) {
            throw new ExcepcionGarantiaInvalida("Los meses de garantia no pueden ser negativos o cero");
        }
        this.mesesGarantia=mesesGarantia;
    }

    @Override
    public double calculateTotalPrice() {
        return getPrecio()*getUnidades()+(getPrecio()*0.05*mesesGarantia);
    }

    
}