package SRC.App;

import java.util.InputMismatchException;

import javax.swing.JOptionPane;

import SRC.Model.ClothingProduct;
import SRC.Model.FoodProduct;
import SRC.Model.Pedido;
import SRC.Model.TechProduct;
import SRC.Model.Excepciones.ExcepcionGarantiaInvalida;
import SRC.Model.Excepciones.ExcepcionSizeInvalido;
import SRC.Model.Excepciones.OperacionInvalida;

public class Main {
    public static void main(String[] args) throws InputMismatchException,OperacionInvalida, NullPointerException, ExcepcionGarantiaInvalida, ExcepcionSizeInvalido {
        int user=12;
        Pedido pedido= new Pedido();
        do {
            try {
                user=Integer.parseInt(JOptionPane.showInputDialog("=== FAST DELIVERY APP ===\n" + //
                                "Presiona\n"+//
                                "1. Agregar producto alimenticio\n" + //
                                "2. Agregar producto tecnológico\n" + //
                                "3. Agregar prenda de ropa\n" + //
                                "4. Mostrar pedido\n" + //
                                "5. Calcular total\n" + //
                                "0. Salir\r"));
            switch (user) {
                case 1:
                    try {
                        String nombreProducto=JOptionPane.showInputDialog("Escribe porfavor el nombre del producto");
                        String id=JOptionPane.showInputDialog("Escriba un id para su producto");
                        double precio=Double.parseDouble(JOptionPane.showInputDialog("Escriba el precio del producto"));
                        int unidades=Integer.parseInt(JOptionPane.showInputDialog("Escriba la cantidad que desea agregar del producto"));
                        pedido.AddProduct(new FoodProduct(id, nombreProducto, precio, unidades));
                    }catch(InputMismatchException p){
                    JOptionPane.showMessageDialog(null, "Error el dato ingresado es incorrecto");
                    }catch(NullPointerException p){
                    JOptionPane.showMessageDialog(null, "El dato no puede ser nulo");
                    }catch(Exception i){
                    JOptionPane.showMessageDialog(null, "Error:"+i);
                    }
                    break;
                case 2:
                    try {
                        String nombreProductoTec=JOptionPane.showInputDialog("Escribe porfavor el nombre del producto");
                        String idTec=JOptionPane.showInputDialog("Escriba un id para su producto");
                        double precioTec=Double.parseDouble(JOptionPane.showInputDialog("Escriba el precio del producto"));
                        int unidadesTec =Integer.parseInt(JOptionPane.showInputDialog("Escriba la cantidad que desea agregar del producto"));
                        int mesesGarantia=Integer.parseInt(JOptionPane.showInputDialog("Escriba los meses de garantia del producto"));
                        pedido.AddProduct(new TechProduct(idTec, nombreProductoTec, precioTec, unidadesTec, mesesGarantia));
                    }  catch (OperacionInvalida e) {
                        JOptionPane.showMessageDialog(null, "Error:"+e);
                    }catch(ExcepcionGarantiaInvalida j){
                        JOptionPane.showMessageDialog(null, "Error:"+j.getMessage());
                    }catch(InputMismatchException p){
                        JOptionPane.showMessageDialog(null, "Error el dato ingresado es incorrecto");
                    }catch(NullPointerException p){
                        JOptionPane.showMessageDialog(null, "El dato no puede ser nulo");
                    }catch(Exception i){
                        JOptionPane.showMessageDialog(null, "Error:"+i);
                    }
                    break;
                case 3:
                try {
                    String nombreProductoModa=JOptionPane.showInputDialog("Escribe porfavor el nombre del producto");
                    String idModa=JOptionPane.showInputDialog("Escriba un id para su producto");
                    double precioModa=Double.parseDouble(JOptionPane.showInputDialog("Escriba el precio del producto"));
                    int unidadesModa =Integer.parseInt(JOptionPane.showInputDialog("Escriba la cantidad que desea agregar del producto"));
                    String size=JOptionPane.showInputDialog("Escriba el tamaño de la prenda que va a comprar");
                    pedido.AddProduct(new ClothingProduct(idModa, nombreProductoModa, precioModa, unidadesModa, size));
                }catch (OperacionInvalida e) {
                    JOptionPane.showMessageDialog(null, "Error:"+e);
                }catch(ExcepcionSizeInvalido t){
                    JOptionPane.showMessageDialog(null, "Error"+t);
                }catch(InputMismatchException p){
                    JOptionPane.showMessageDialog(null, "Error el dato ingresado es incorrecto");
                }catch(NullPointerException p){
                    JOptionPane.showMessageDialog(null, "El dato no puede ser nulo");
                }catch(Exception i){
                    JOptionPane.showMessageDialog(null, "Error:"+i);
                }
                break;
                case 4:
                    System.out.println(pedido.ShowinfoOrder());
                    break;
                case 5:
                    JOptionPane.showMessageDialog(null, "El valor total del pedido es de:$"+pedido.calculateTotalPrice());
                    break;
            }
            } catch(InputMismatchException p){
                JOptionPane.showMessageDialog(null, "Error el dato ingresado es incorrecto");
            }catch(NullPointerException p){
                JOptionPane.showMessageDialog(null, "El dato no puede ser nulo");
            }catch(Exception i){
                JOptionPane.showMessageDialog(null, "Error:"+i);
            }
        } while (user!=0);
    }
    
}