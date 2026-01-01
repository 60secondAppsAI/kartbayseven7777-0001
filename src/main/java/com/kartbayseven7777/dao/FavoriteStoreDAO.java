package com.kartbayseven7777.dao;

import java.util.List;

import com.kartbayseven7777.dao.GenericDAO;
import com.kartbayseven7777.domain.FavoriteStore;





public interface FavoriteStoreDAO extends GenericDAO<FavoriteStore, Integer> {
  
	List<FavoriteStore> findAll();
	






}


