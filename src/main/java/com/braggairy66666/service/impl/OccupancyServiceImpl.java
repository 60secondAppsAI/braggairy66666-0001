package com.braggairy66666.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.braggairy66666.dao.GenericDAO;
import com.braggairy66666.service.GenericService;
import com.braggairy66666.service.impl.GenericServiceImpl;
import com.braggairy66666.dao.OccupancyDAO;
import com.braggairy66666.domain.Occupancy;
import com.braggairy66666.dto.OccupancyDTO;
import com.braggairy66666.dto.OccupancySearchDTO;
import com.braggairy66666.dto.OccupancyPageDTO;
import com.braggairy66666.dto.OccupancyConvertCriteriaDTO;
import com.braggairy66666.dto.common.RequestDTO;
import com.braggairy66666.dto.common.ResultDTO;
import com.braggairy66666.service.OccupancyService;
import com.braggairy66666.util.ControllerUtils;





@Service
public class OccupancyServiceImpl extends GenericServiceImpl<Occupancy, Integer> implements OccupancyService {

    private final static Logger logger = LoggerFactory.getLogger(OccupancyServiceImpl.class);

	@Autowired
	OccupancyDAO occupancyDao;

	


	@Override
	public GenericDAO<Occupancy, Integer> getDAO() {
		return (GenericDAO<Occupancy, Integer>) occupancyDao;
	}
	
	public List<Occupancy> findAll () {
		List<Occupancy> occupancys = occupancyDao.findAll();
		
		return occupancys;	
		
	}

	public ResultDTO addOccupancy(OccupancyDTO occupancyDTO, RequestDTO requestDTO) {

		Occupancy occupancy = new Occupancy();

		occupancy.setOccupancyId(occupancyDTO.getOccupancyId());


		occupancy.setMaxGuests(occupancyDTO.getMaxGuests());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		occupancy = occupancyDao.save(occupancy);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Occupancy> getAllOccupancys(Pageable pageable) {
		return occupancyDao.findAll(pageable);
	}

	public Page<Occupancy> getAllOccupancys(Specification<Occupancy> spec, Pageable pageable) {
		return occupancyDao.findAll(spec, pageable);
	}

	public ResponseEntity<OccupancyPageDTO> getOccupancys(OccupancySearchDTO occupancySearchDTO) {
	
			Integer occupancyId = occupancySearchDTO.getOccupancyId(); 
  			String sortBy = occupancySearchDTO.getSortBy();
			String sortOrder = occupancySearchDTO.getSortOrder();
			String searchQuery = occupancySearchDTO.getSearchQuery();
			Integer page = occupancySearchDTO.getPage();
			Integer size = occupancySearchDTO.getSize();

	        Specification<Occupancy> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, occupancyId, "occupancyId"); 
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Occupancy> occupancys = this.getAllOccupancys(spec, pageable);
		
		//System.out.println(String.valueOf(occupancys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(occupancys.getTotalPages()));
		
		List<Occupancy> occupancysList = occupancys.getContent();
		
		OccupancyConvertCriteriaDTO convertCriteria = new OccupancyConvertCriteriaDTO();
		List<OccupancyDTO> occupancyDTOs = this.convertOccupancysToOccupancyDTOs(occupancysList,convertCriteria);
		
		OccupancyPageDTO occupancyPageDTO = new OccupancyPageDTO();
		occupancyPageDTO.setOccupancys(occupancyDTOs);
		occupancyPageDTO.setTotalElements(occupancys.getTotalElements());
		return ResponseEntity.ok(occupancyPageDTO);
	}

	public List<OccupancyDTO> convertOccupancysToOccupancyDTOs(List<Occupancy> occupancys, OccupancyConvertCriteriaDTO convertCriteria) {
		
		List<OccupancyDTO> occupancyDTOs = new ArrayList<OccupancyDTO>();
		
		for (Occupancy occupancy : occupancys) {
			occupancyDTOs.add(convertOccupancyToOccupancyDTO(occupancy,convertCriteria));
		}
		
		return occupancyDTOs;

	}
	
	public OccupancyDTO convertOccupancyToOccupancyDTO(Occupancy occupancy, OccupancyConvertCriteriaDTO convertCriteria) {
		
		OccupancyDTO occupancyDTO = new OccupancyDTO();
		
		occupancyDTO.setOccupancyId(occupancy.getOccupancyId());

	
		occupancyDTO.setMaxGuests(occupancy.getMaxGuests());

	

		
		return occupancyDTO;
	}

	public ResultDTO updateOccupancy(OccupancyDTO occupancyDTO, RequestDTO requestDTO) {
		
		Occupancy occupancy = occupancyDao.getById(occupancyDTO.getOccupancyId());

		occupancy.setOccupancyId(ControllerUtils.setValue(occupancy.getOccupancyId(), occupancyDTO.getOccupancyId()));

		occupancy.setMaxGuests(ControllerUtils.setValue(occupancy.getMaxGuests(), occupancyDTO.getMaxGuests()));



        occupancy = occupancyDao.save(occupancy);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public OccupancyDTO getOccupancyDTOById(Integer occupancyId) {
	
		Occupancy occupancy = occupancyDao.getById(occupancyId);
			
		
		OccupancyConvertCriteriaDTO convertCriteria = new OccupancyConvertCriteriaDTO();
		return(this.convertOccupancyToOccupancyDTO(occupancy,convertCriteria));
	}







}
