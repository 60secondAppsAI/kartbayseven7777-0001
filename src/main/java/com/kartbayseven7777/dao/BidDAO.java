package com.kartbayseven7777.dao;

import java.util.List;

import com.kartbayseven7777.dao.GenericDAO;
import com.kartbayseven7777.domain.Bid;





public interface BidDAO extends GenericDAO<Bid, Integer> {
  
	List<Bid> findAll();
	






}


