package crudArticulos;

import java.util.ArrayList;
import java.util.Scanner;

public class CrudArticulos implements InterfaceCrud<Articulo> {

    private ArrayList<Articulo> articulos;
    private ArrayList<Categoria> categorias;

    // Constructor por parametros

    public CrudArticulos(ArrayList<Articulo> articulos, ArrayList<Categoria> categorias) {
        this.articulos = articulos;
        this.categorias = categorias;
    }

    // Metodo creacion articulo
    @Override
    public void crear(Scanner sc) {
        System.out.println("Ingrese el nombre del articulo");
        String nombreArticulo = sc.nextLine();
        System.out.println("Ingrese precio del articulo");
        double precioArticulo = sc.nextDouble();
        sc.nextLine();
        System.out.println("Ingrese ID de categoria existente");
        int idCategoria = sc.nextInt();
        sc.nextLine();

        Categoria categoriaSeleccionada = null;
        for (Categoria cat : categorias) {
            if (cat.getIdCategoria() == idCategoria) {
                categoriaSeleccionada = cat;
                break;
            }
        }

        if (categoriaSeleccionada == null) {
            System.out.println("ID de categoria seleccionada no existe, no se puede crear el articulo");

            return;
        }

        Articulo articuloNuevo = new Articulo(nombreArticulo, precioArticulo, categoriaSeleccionada);
        articulos.add(articuloNuevo);
        System.out.println("Articulo agregado correctamente");

    
    }

    // Metodo listar articulos
    @Override
    public void listar() {
        for (Articulo a : articulos) {
            System.out.println(a.toString());
        }

    }

    // Metodo listar articulo especifico
    @Override
    public void listar(int id) {
        for (Articulo a : articulos) {
            if (a.getIdProducto() == id) {
                System.out.println(a.toString());
                return;
            }
        }
        System.out.println("No se econtró el ID especificado");

    }

    // Metodo eliminar articulo
    @Override
    public void eliminar(int id) {
        for (int i = 0; i < articulos.size(); i++) {
            if (articulos.get(i).getIdProducto() == id) {
                articulos.remove(i);
                System.out.println("Articulo eliminado exitosamente");
                return;
            }
        }
        System.out.println("ID articulo no encontrado");

    }

    // Metodo actualizar producto
    @Override
    public void actualizar(Scanner sc) {
        System.out.println("Ingrese ID de articulo a actualizar");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Ingrese el nombre nuevo");
        String nombreNuevo = sc.nextLine();
        System.out.println("Ingrese el precio nuevo");
        double precioNuevo = sc.nextDouble();
        sc.nextLine();
        System.out.println("Desea actualizar categoria? (1.Si - 2. No)");
        int opcionCat = sc.nextInt();
        sc.nextLine();
        if (opcionCat == 1) {
            System.out.println("Ingrese Id de categoria existente");
            int idCategoria = sc.nextInt();
            sc.nextLine();

            Categoria categoriaSeleccionada = null;
            for (Categoria cat : categorias) {
                if (cat.getIdCategoria() == idCategoria) {
                    categoriaSeleccionada = cat;
                    break;
                }
            }

            if (categoriaSeleccionada == null) {
                System.out.println("No se encontró la categoria, no puede modificar el articulo");
                return;
            }

            for (Articulo a : articulos) {
                if (a.getIdProducto() == id) {
                    a.setNombreProducto(nombreNuevo);
                    a.setPrecioProducto(precioNuevo);
                    a.setCategoria(categoriaSeleccionada);
                    System.out.println("Articulo actualizado con exito");
                    return;
                }
            }
            System.out.println("No se encontro ID de articulo especificado");

        } else {

            for (Articulo a : articulos) {
                if (a.getIdProducto() == id) {
                    a.setNombreProducto(nombreNuevo);
                    a.setPrecioProducto(precioNuevo);
                    System.out.println("Articulo actualizado con exito");
                    return;
                }
            }
            System.out.println("No se encontro ID de articulo especificado");
        }


    }

    @Override
    public void mostrarMenu(Scanner sc) {
        
        int opcion = 0;
        
        do {
            System.out.println("-----Menu Articulo------");
            System.out.println("1) Crear articulo");
            System.out.println("2) Listar todos los articulos");
            System.out.println("3) Listar ID especifico");
            System.out.println("4) Eliminar articulo");
            System.out.println("5) Modificar articulo");
            System.out.println("0) Volver al menu anterior");
            System.out.println("\n Indique la opccion requerida:");
    
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    crear(sc);
                    break;
                case 2:
                    listar();
                    break;
                case 3:
                    System.out.println("Ingrese ID de articulo");
                    int id = sc.nextInt();
                    sc.nextLine();
                    listar(id);
                    break;
                case 4:
                    System.out.println("Ingrese Id de articulo a eliminar");
                    int idEliminar = sc.nextInt();
                    sc.nextLine();
                    eliminar(idEliminar);
                    break;
                case 5: 
                    actualizar(sc);
                    break;
                case 0:
                    System.out.println("Volviendo al menu principal");
                    break;
                default:
                System.out.println("Opcion invalida");
                    break;

                }
            } while (opcion != 0);
            
            
        

    }

}
