package org.poointerface;

import org.poointerface.modelo.Cliente;
import org.poointerface.repositorio.*;

public class AppRepositorio {
    public static void main(String[] args) {
        CrudRepositorio<Cliente> repo = new ClienteLisRepositorio();
        repo.crear(new Cliente("Luis", "Ramos"));
        repo.crear(new Cliente("Carlos", "Gomez"));
        repo.crear(new Cliente("Mateo", "Petro"));
        repo.crear(new Cliente("Kevin", "Cuesta"));
        var clientes = repo.listar();
        clientes.forEach(System.out::println);

        System.out.println("===== Paginable =====");
        var paginable = ((PaginableRepositorio<Cliente>) repo).listar(1, 3);
        paginable.forEach(cliente -> System.out.println(cliente));
        System.out.println("===== Ordenar =====");
        var clientesOrdenAsc = ((OrdenableRepositorio<Cliente>) repo)
                .listar("nombre", Direccion.ASC);

        for (var cliente : clientesOrdenAsc) {
            System.out.println(cliente);
        }

        System.out.println("===== Editar =====");
        var beaActualizar = new Cliente("Bea", "Manga");
        beaActualizar.setId(2);
        repo.editar(beaActualizar);
        var bea = repo.porId(2);
        System.out.println(bea);

        /*System.out.println("===== Eliminar =====");
        repo.eliminar(2);
        repo.listar().forEach(System.out::println);*/
    }
}
