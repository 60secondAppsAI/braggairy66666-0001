package com.braggairy66666.dao;

import java.util.List;

import com.braggairy66666.dao.GenericDAO;
import com.braggairy66666.domain.Promotion;





public interface PromotionDAO extends GenericDAO<Promotion, Integer> {
  
	List<Promotion> findAll();
	






}


