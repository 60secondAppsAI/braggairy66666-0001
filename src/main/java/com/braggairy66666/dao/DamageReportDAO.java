package com.braggairy66666.dao;

import java.util.List;

import com.braggairy66666.dao.GenericDAO;
import com.braggairy66666.domain.DamageReport;





public interface DamageReportDAO extends GenericDAO<DamageReport, Integer> {
  
	List<DamageReport> findAll();
	






}


