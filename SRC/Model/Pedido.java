package SRC.Model;

import java.util.ArrayList;
/**
 * Clase que representa los pedido del usuario
 * @author Julian Moreno
 * @version 1.0
 */
public class Pedido {
    private ArrayList<Productos>listaProductosPedidos;
    public Pedido(){
        this.listaProductosPedidos=new ArrayList<>();
    }
    /**
     * Metodo para añadir productos
     * @param producto producto a añadir
     */
    public void AddProduct(Productos producto){
        listaProductosPedidos.add(producto);
    }
    /**
     * Metodo para mostrar informacion del pedido
     * @return informacion del pedido
     */
    public String ShowinfoOrder(){
        String info="";
        for (Productos productos : listaProductosPedidos) {
            info+="Producto: Nombre:"+productos.getNombre()+"|Precio:"+productos.getPrecio()+"|Unidades:"+productos.getUnidades()+"\n";
        }
        return info;
    }
    /**
     * Metodo para calcular el precio total
     * @return precio total del pedido
     */
    public double calculateTotalPrice(){
        double totalPrice=0;
        for (Productos productos : listaProductosPedidos) {
            totalPrice+=productos.calculateTotalPrice();
        }
        return totalPrice;
    }
    public ArrayList<Productos> getListaProductosPedidos() {
        return listaProductosPedidos;
    }
    public void setListaProductosPedidos(ArrayList<Productos> listaProductosPedidos) {
        this.listaProductosPedidos = listaProductosPedidos;
    }
    
}
