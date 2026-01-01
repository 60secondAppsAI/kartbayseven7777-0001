package com.kartbayseven7777.service;

import com.kartbayseven7777.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}