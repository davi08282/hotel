package com.davi.hotel.dao;

import java.util.List;

public interface CrudDAO<T> {

    // INSERIR
    void inserir(T obj);

    // ATUALIZAR
    void atualizar(T obj);

    // EXCLUIR
    void excluir(int id);

    // LISTAR
    List<T> listar();

    // BUSCAR POR ID
    T buscarPorId(int id);
}