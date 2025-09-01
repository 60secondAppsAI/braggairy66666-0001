package com.braggairy66666.dao;

import java.util.List;

import com.braggairy66666.dao.GenericDAO;
import com.braggairy66666.domain.Feature;





public interface FeatureDAO extends GenericDAO<Feature, Integer> {
  
	List<Feature> findAll();
	






}


