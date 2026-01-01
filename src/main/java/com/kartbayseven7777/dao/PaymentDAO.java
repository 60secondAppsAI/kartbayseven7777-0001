package com.kartbayseven7777.dao;

import java.util.List;

import com.kartbayseven7777.dao.GenericDAO;
import com.kartbayseven7777.domain.Payment;





public interface PaymentDAO extends GenericDAO<Payment, Integer> {
  
	List<Payment> findAll();
	






}


