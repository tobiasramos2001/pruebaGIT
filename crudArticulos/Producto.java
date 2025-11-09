package crudArticulos;

public abstract class Producto {
    private int idProducto;
    private String nombreProducto;
    private double precioProducto;
    private static int contador=0;


//Constructor por defecto
public Producto(){
    this.idProducto=++contador;
    this.nombreProducto="";
    this.precioProducto=0;
}

//Constructo por parametros
    public Producto(String nombreProducto, double precioProducto){
        this.idProducto=++contador;
        this.nombreProducto=nombreProducto;
        this.precioProducto=precioProducto;
    }

    //Getters & Setters

    public int getIdProducto(){
        return this.idProducto;
    }

    public String getNombreProducto(){
        return this.nombreProducto;
    }

    public void setNombreProducto( String nombreProductoNuevo){
        this.nombreProducto=nombreProductoNuevo;
    }
   
    public double getPrecioProducto(){
        return this.precioProducto;
    }

    public void setPrecioProducto(double precioProductoNuevo){
        this.precioProducto=precioProductoNuevo;
    }

    // Metodo toStrting
    @Override
    public String toString() {
        return "Producto (ID: " +this.idProducto + "- Nombre producto: " + this.nombreProducto + " - Precio producto: " + this.precioProducto;
    }



}
