package com.kartbayseven7777.dao;

import java.util.List;

import com.kartbayseven7777.dao.GenericDAO;
import com.kartbayseven7777.domain.OrderItem;





public interface OrderItemDAO extends GenericDAO<OrderItem, Integer> {
  
	List<OrderItem> findAll();
	






}


