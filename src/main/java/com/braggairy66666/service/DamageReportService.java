package com.braggairy66666.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy66666.domain.DamageReport;
import com.braggairy66666.dto.DamageReportDTO;
import com.braggairy66666.dto.DamageReportSearchDTO;
import com.braggairy66666.dto.DamageReportPageDTO;
import com.braggairy66666.dto.DamageReportConvertCriteriaDTO;
import com.braggairy66666.service.GenericService;
import com.braggairy66666.dto.common.RequestDTO;
import com.braggairy66666.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface DamageReportService extends GenericService<DamageReport, Integer> {

	List<DamageReport> findAll();

	ResultDTO addDamageReport(DamageReportDTO damageReportDTO, RequestDTO requestDTO);

	ResultDTO updateDamageReport(DamageReportDTO damageReportDTO, RequestDTO requestDTO);

    Page<DamageReport> getAllDamageReports(Pageable pageable);

    Page<DamageReport> getAllDamageReports(Specification<DamageReport> spec, Pageable pageable);

	ResponseEntity<DamageReportPageDTO> getDamageReports(DamageReportSearchDTO damageReportSearchDTO);
	
	List<DamageReportDTO> convertDamageReportsToDamageReportDTOs(List<DamageReport> damageReports, DamageReportConvertCriteriaDTO convertCriteria);

	DamageReportDTO getDamageReportDTOById(Integer damageReportId);







}





