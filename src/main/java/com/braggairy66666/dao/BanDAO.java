package com.braggairy66666.dao;

import java.util.List;

import com.braggairy66666.dao.GenericDAO;
import com.braggairy66666.domain.Ban;





public interface BanDAO extends GenericDAO<Ban, Integer> {
  
	List<Ban> findAll();
	






}


