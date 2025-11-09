package crudArticulos;

public class Articulo extends Producto {

    private Categoria categoria;

    //Constructor por parametros
    public Articulo(String nombreProducto, double precioProducto, Categoria categoria){
        super(nombreProducto,precioProducto);
        this.categoria=categoria;
    }

    //Getter & Setter

    public Categoria getCategoria(){
        return this.categoria;
    }

    public void setCategoria(Categoria categoriaNueva){
        this.categoria=categoriaNueva;
    }

    //Metodo toString
    @Override
    public String toString() {
        return super.toString() + " - Categoria: " + (categoria != null ? categoria.getNombreCategoria() + ")" : "Sin categoria");
    } 

}
