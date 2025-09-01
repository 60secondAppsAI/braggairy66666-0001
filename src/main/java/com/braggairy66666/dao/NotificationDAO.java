package com.braggairy66666.dao;

import java.util.List;

import com.braggairy66666.dao.GenericDAO;
import com.braggairy66666.domain.Notification;





public interface NotificationDAO extends GenericDAO<Notification, Integer> {
  
	List<Notification> findAll();
	






}


