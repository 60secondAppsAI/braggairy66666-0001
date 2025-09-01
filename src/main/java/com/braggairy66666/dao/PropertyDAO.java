package com.braggairy66666.dao;

import java.util.List;

import com.braggairy66666.dao.GenericDAO;
import com.braggairy66666.domain.Property;





public interface PropertyDAO extends GenericDAO<Property, Integer> {
  
	List<Property> findAll();
	






}


