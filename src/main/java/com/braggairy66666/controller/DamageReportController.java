package com.braggairy66666.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.braggairy66666.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggairy66666.domain.DamageReport;
import com.braggairy66666.dto.DamageReportDTO;
import com.braggairy66666.dto.DamageReportSearchDTO;
import com.braggairy66666.dto.DamageReportPageDTO;
import com.braggairy66666.service.DamageReportService;
import com.braggairy66666.dto.common.RequestDTO;
import com.braggairy66666.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/damageReport")
@RestController
public class DamageReportController {

	private final static Logger logger = LoggerFactory.getLogger(DamageReportController.class);

	@Autowired
	DamageReportService damageReportService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<DamageReport> getAll() {

		List<DamageReport> damageReports = damageReportService.findAll();
		
		return damageReports;	
	}

	@GetMapping(value = "/{damageReportId}")
	@ResponseBody
	public DamageReportDTO getDamageReport(@PathVariable Integer damageReportId) {
		
		return (damageReportService.getDamageReportDTOById(damageReportId));
	}

 	@RequestMapping(value = "/addDamageReport", method = RequestMethod.POST)
	public ResponseEntity<?> addDamageReport(@RequestBody DamageReportDTO damageReportDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = damageReportService.addDamageReport(damageReportDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/damageReports")
	public ResponseEntity<DamageReportPageDTO> getDamageReports(DamageReportSearchDTO damageReportSearchDTO) {
 
		return damageReportService.getDamageReports(damageReportSearchDTO);
	}	

	@RequestMapping(value = "/updateDamageReport", method = RequestMethod.POST)
	public ResponseEntity<?> updateDamageReport(@RequestBody DamageReportDTO damageReportDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = damageReportService.updateDamageReport(damageReportDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
