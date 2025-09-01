package com.braggairy66666.dao;

import java.util.List;

import com.braggairy66666.dao.GenericDAO;
import com.braggairy66666.domain.Occupancy;





public interface OccupancyDAO extends GenericDAO<Occupancy, Integer> {
  
	List<Occupancy> findAll();
	






}


