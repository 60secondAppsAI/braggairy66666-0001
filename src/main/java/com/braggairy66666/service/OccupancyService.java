package com.braggairy66666.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy66666.domain.Occupancy;
import com.braggairy66666.dto.OccupancyDTO;
import com.braggairy66666.dto.OccupancySearchDTO;
import com.braggairy66666.dto.OccupancyPageDTO;
import com.braggairy66666.dto.OccupancyConvertCriteriaDTO;
import com.braggairy66666.service.GenericService;
import com.braggairy66666.dto.common.RequestDTO;
import com.braggairy66666.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface OccupancyService extends GenericService<Occupancy, Integer> {

	List<Occupancy> findAll();

	ResultDTO addOccupancy(OccupancyDTO occupancyDTO, RequestDTO requestDTO);

	ResultDTO updateOccupancy(OccupancyDTO occupancyDTO, RequestDTO requestDTO);

    Page<Occupancy> getAllOccupancys(Pageable pageable);

    Page<Occupancy> getAllOccupancys(Specification<Occupancy> spec, Pageable pageable);

	ResponseEntity<OccupancyPageDTO> getOccupancys(OccupancySearchDTO occupancySearchDTO);
	
	List<OccupancyDTO> convertOccupancysToOccupancyDTOs(List<Occupancy> occupancys, OccupancyConvertCriteriaDTO convertCriteria);

	OccupancyDTO getOccupancyDTOById(Integer occupancyId);







}





