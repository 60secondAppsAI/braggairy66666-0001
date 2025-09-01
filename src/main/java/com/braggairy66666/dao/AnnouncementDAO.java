package com.braggairy66666.dao;

import java.util.List;

import com.braggairy66666.dao.GenericDAO;
import com.braggairy66666.domain.Announcement;





public interface AnnouncementDAO extends GenericDAO<Announcement, Integer> {
  
	List<Announcement> findAll();
	






}


