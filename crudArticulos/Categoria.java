package crudArticulos;

public class Categoria {
    
    private int idCategoria;
    private String nombreCategoria;

    private static int contador=0;

    //Constructor por defecto
    public Categoria(){
        this.idCategoria=++contador;
        this.nombreCategoria="";
    }
    //Constructor por parametros
    public Categoria (String nombreCategoria){
        this.idCategoria=++contador;
        this.nombreCategoria=nombreCategoria;
    }

    //Getters & Setters

    public int getIdCategoria(){
        return this.idCategoria;
    }

    public String getNombreCategoria(){
        return this.nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoriaNuevo){
        this.nombreCategoria=nombreCategoriaNuevo;
    }

    @Override
    public String toString() {
        return "Categoria: (ID: " +this.idCategoria + " -  Nombre categoria: " + this.nombreCategoria + ")";
    }
}
