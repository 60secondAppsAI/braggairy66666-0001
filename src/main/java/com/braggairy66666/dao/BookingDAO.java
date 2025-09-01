package com.braggairy66666.dao;

import java.util.List;

import com.braggairy66666.dao.GenericDAO;
import com.braggairy66666.domain.Booking;





public interface BookingDAO extends GenericDAO<Booking, Integer> {
  
	List<Booking> findAll();
	






}


