package org.poointerface.repositorio;

import java.util.List;

public interface PaginableRepositorio<T> {
    List<T> listar(int desde, int hasta);
}
package org.poointerface.repositorio;

import org.poointerface.modelo.Cliente;

import java.util.List;

public interface PaginableRepositorio {
    List<Cliente>  listar(int desde, int hasta);
}
