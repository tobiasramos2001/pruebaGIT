package crudArticulos;

import java.util.Scanner;

public interface InterfaceCrud<T> {

    void crear (Scanner sc);
    void listar();
    void eliminar(int id);
    void actualizar(Scanner sc);
    void listar(int id);

    void mostrarMenu(Scanner sc);
}
