package crudArticulos;

import java.util.Scanner;
import java.util.ArrayList;

public class main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Categoria> listaCategorias = new ArrayList<>();
        ArrayList<Articulo> listaArticulos = new ArrayList<>();

        CrudArticulos crudArticulos = new CrudArticulos(listaArticulos, listaCategorias);
        CrudCategorias crudCategorias = new CrudCategorias(listaCategorias);

        int opcion = 0;

        do {
            System.out.println("Indique a que menu dese acceder");
            System.out.println("1) Menu Articulos");
            System.out.println("2) Menu categorias");
            System.out.println("O-Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    crudArticulos.mostrarMenu(sc);
                    break;
                case 2:
                    crudCategorias.mostrarMenu(sc);
                    break;
                case 0:
                    System.out.println("Saliendo del sistema");
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        } while (opcion != 0);
        sc.close();
    }
}
