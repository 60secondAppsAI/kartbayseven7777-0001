package com.kartbayseven7777.dao;

import java.util.List;

import com.kartbayseven7777.dao.GenericDAO;
import com.kartbayseven7777.domain.Auction;





public interface AuctionDAO extends GenericDAO<Auction, Integer> {
  
	List<Auction> findAll();
	






}


