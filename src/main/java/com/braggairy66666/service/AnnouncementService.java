package com.braggairy66666.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy66666.domain.Announcement;
import com.braggairy66666.dto.AnnouncementDTO;
import com.braggairy66666.dto.AnnouncementSearchDTO;
import com.braggairy66666.dto.AnnouncementPageDTO;
import com.braggairy66666.dto.AnnouncementConvertCriteriaDTO;
import com.braggairy66666.service.GenericService;
import com.braggairy66666.dto.common.RequestDTO;
import com.braggairy66666.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AnnouncementService extends GenericService<Announcement, Integer> {

	List<Announcement> findAll();

	ResultDTO addAnnouncement(AnnouncementDTO announcementDTO, RequestDTO requestDTO);

	ResultDTO updateAnnouncement(AnnouncementDTO announcementDTO, RequestDTO requestDTO);

    Page<Announcement> getAllAnnouncements(Pageable pageable);

    Page<Announcement> getAllAnnouncements(Specification<Announcement> spec, Pageable pageable);

	ResponseEntity<AnnouncementPageDTO> getAnnouncements(AnnouncementSearchDTO announcementSearchDTO);
	
	List<AnnouncementDTO> convertAnnouncementsToAnnouncementDTOs(List<Announcement> announcements, AnnouncementConvertCriteriaDTO convertCriteria);

	AnnouncementDTO getAnnouncementDTOById(Integer announcementId);







}





