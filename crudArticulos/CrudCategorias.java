package crudArticulos;

import java.util.ArrayList;
import java.util.Scanner;

public class CrudCategorias implements InterfaceCrud<Categoria>{

    private ArrayList <Categoria> categorias;

    //Constructor por parametros
    public CrudCategorias(ArrayList<Categoria> categorias){
        this.categorias=categorias;
    }

    //Metodo para crear categoria 
    @Override
    public void crear(Scanner sc) {
        System.out.println("Ingrese nombre de categoria");
        String nombreCat= sc.nextLine();
        if(!nombreCat.trim().isEmpty()){
            Categoria nuevaCategoria = new Categoria(nombreCat);
            categorias.add(nuevaCategoria);
            System.out.println("Categoria creada con exito");
            return;
        }else{
            System.out.println("El nombre no puede estar vacio");
        }

    }

    //Metodo para listar categorias
    @Override
    public void listar() {
        for(Categoria c : categorias){
            System.out.println(c.toString());
        }
    }

    //Metodo para listar categoria
    @Override
    public void listar(int id) {
        for(Categoria c : categorias){
            if(c.getIdCategoria()==id){
                System.out.println(c.toString());     
                return;
            }
        }
        System.out.println("ID de categoria inexistente");
    }


    //Metodo para actualizar categoria

    @Override
    public void actualizar(Scanner sc){
        System.out.println("Ingrese ID de categoria a actualizar");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.println("Ingrese el nuevo nombre");
        String nombreNuevo=sc.nextLine();
        for(Categoria c: categorias){
            if(c.getIdCategoria()==id){
                c.setNombreCategoria(nombreNuevo);
                System.out.println("Categoria actualizada correctamente");
                return;
            }
        }
        System.out.println("No se encontro categoria con ID especificado");
        
    }
    
    //Metodo para eliminar categoria

    @Override
    public void eliminar(int id) {
        for(int i=0; i<categorias.size();i++){
            if(categorias.get(i).getIdCategoria()==id){
                categorias.remove(i);
                System.out.println("Categoria eliminada exitosamente");
                return;
            }
        }
        System.out.println("No se encontró ID especificado");
    }

    //Metodo para mostrar menu
    @Override
    public void mostrarMenu(Scanner sc) {
        int opcion=0;
        do {
            System.out.println("-----Menu Categorias------");
            System.out.println("1) Crear categoria");
            System.out.println("2) Listar todas las categorias");
            System.out.println("3) Listar ID especifico ");
            System.out.println("4) Eliminar categoria");
            System.out.println("5) Modificar categoria");
            System.out.println("0) Volver al menu anterior");
            System.out.println("\n Indique la opccion requerida");
            opcion=sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    crear(sc);
                    break;
                case 2:
                    listar();
                    break;
                case 3:
                    System.out.println("Ingrese un ID");
                    int id=sc.nextInt();
                    sc.nextLine();
                    listar(id);
                    break;
                case 4: 
                    System.out.println("Ingrese ID de categoria a eliminar");
                    int idEliminar=sc.nextInt();
                    sc.nextLine();
                    eliminar(idEliminar);
                    break;
                case 5: 
                    actualizar(sc);
                    break;
                case 0:
                    System.out.println("Volviendo al menu anterior");
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
            
        } while (opcion!=0);
        
        
    }
    
}
