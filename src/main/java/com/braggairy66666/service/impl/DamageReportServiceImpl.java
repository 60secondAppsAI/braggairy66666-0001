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
import com.braggairy66666.dao.DamageReportDAO;
import com.braggairy66666.domain.DamageReport;
import com.braggairy66666.dto.DamageReportDTO;
import com.braggairy66666.dto.DamageReportSearchDTO;
import com.braggairy66666.dto.DamageReportPageDTO;
import com.braggairy66666.dto.DamageReportConvertCriteriaDTO;
import com.braggairy66666.dto.common.RequestDTO;
import com.braggairy66666.dto.common.ResultDTO;
import com.braggairy66666.service.DamageReportService;
import com.braggairy66666.util.ControllerUtils;





@Service
public class DamageReportServiceImpl extends GenericServiceImpl<DamageReport, Integer> implements DamageReportService {

    private final static Logger logger = LoggerFactory.getLogger(DamageReportServiceImpl.class);

	@Autowired
	DamageReportDAO damageReportDao;

	


	@Override
	public GenericDAO<DamageReport, Integer> getDAO() {
		return (GenericDAO<DamageReport, Integer>) damageReportDao;
	}
	
	public List<DamageReport> findAll () {
		List<DamageReport> damageReports = damageReportDao.findAll();
		
		return damageReports;	
		
	}

	public ResultDTO addDamageReport(DamageReportDTO damageReportDTO, RequestDTO requestDTO) {

		DamageReport damageReport = new DamageReport();

		damageReport.setDamageReportId(damageReportDTO.getDamageReportId());


		damageReport.setDescription(damageReportDTO.getDescription());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		damageReport = damageReportDao.save(damageReport);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<DamageReport> getAllDamageReports(Pageable pageable) {
		return damageReportDao.findAll(pageable);
	}

	public Page<DamageReport> getAllDamageReports(Specification<DamageReport> spec, Pageable pageable) {
		return damageReportDao.findAll(spec, pageable);
	}

	public ResponseEntity<DamageReportPageDTO> getDamageReports(DamageReportSearchDTO damageReportSearchDTO) {
	
			Integer damageReportId = damageReportSearchDTO.getDamageReportId(); 
 			String description = damageReportSearchDTO.getDescription(); 
 			String sortBy = damageReportSearchDTO.getSortBy();
			String sortOrder = damageReportSearchDTO.getSortOrder();
			String searchQuery = damageReportSearchDTO.getSearchQuery();
			Integer page = damageReportSearchDTO.getPage();
			Integer size = damageReportSearchDTO.getSize();

	        Specification<DamageReport> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, damageReportId, "damageReportId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<DamageReport> damageReports = this.getAllDamageReports(spec, pageable);
		
		//System.out.println(String.valueOf(damageReports.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(damageReports.getTotalPages()));
		
		List<DamageReport> damageReportsList = damageReports.getContent();
		
		DamageReportConvertCriteriaDTO convertCriteria = new DamageReportConvertCriteriaDTO();
		List<DamageReportDTO> damageReportDTOs = this.convertDamageReportsToDamageReportDTOs(damageReportsList,convertCriteria);
		
		DamageReportPageDTO damageReportPageDTO = new DamageReportPageDTO();
		damageReportPageDTO.setDamageReports(damageReportDTOs);
		damageReportPageDTO.setTotalElements(damageReports.getTotalElements());
		return ResponseEntity.ok(damageReportPageDTO);
	}

	public List<DamageReportDTO> convertDamageReportsToDamageReportDTOs(List<DamageReport> damageReports, DamageReportConvertCriteriaDTO convertCriteria) {
		
		List<DamageReportDTO> damageReportDTOs = new ArrayList<DamageReportDTO>();
		
		for (DamageReport damageReport : damageReports) {
			damageReportDTOs.add(convertDamageReportToDamageReportDTO(damageReport,convertCriteria));
		}
		
		return damageReportDTOs;

	}
	
	public DamageReportDTO convertDamageReportToDamageReportDTO(DamageReport damageReport, DamageReportConvertCriteriaDTO convertCriteria) {
		
		DamageReportDTO damageReportDTO = new DamageReportDTO();
		
		damageReportDTO.setDamageReportId(damageReport.getDamageReportId());

	
		damageReportDTO.setDescription(damageReport.getDescription());

	

		
		return damageReportDTO;
	}

	public ResultDTO updateDamageReport(DamageReportDTO damageReportDTO, RequestDTO requestDTO) {
		
		DamageReport damageReport = damageReportDao.getById(damageReportDTO.getDamageReportId());

		damageReport.setDamageReportId(ControllerUtils.setValue(damageReport.getDamageReportId(), damageReportDTO.getDamageReportId()));

		damageReport.setDescription(ControllerUtils.setValue(damageReport.getDescription(), damageReportDTO.getDescription()));



        damageReport = damageReportDao.save(damageReport);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public DamageReportDTO getDamageReportDTOById(Integer damageReportId) {
	
		DamageReport damageReport = damageReportDao.getById(damageReportId);
			
		
		DamageReportConvertCriteriaDTO convertCriteria = new DamageReportConvertCriteriaDTO();
		return(this.convertDamageReportToDamageReportDTO(damageReport,convertCriteria));
	}







}
