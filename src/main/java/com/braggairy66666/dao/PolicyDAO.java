package com.braggairy66666.dao;

import java.util.List;

import com.braggairy66666.dao.GenericDAO;
import com.braggairy66666.domain.Policy;





public interface PolicyDAO extends GenericDAO<Policy, Integer> {
  
	List<Policy> findAll();
	






}


