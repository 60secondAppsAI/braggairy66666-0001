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

import com.braggairy66666.domain.Ban;
import com.braggairy66666.dto.BanDTO;
import com.braggairy66666.dto.BanSearchDTO;
import com.braggairy66666.dto.BanPageDTO;
import com.braggairy66666.service.BanService;
import com.braggairy66666.dto.common.RequestDTO;
import com.braggairy66666.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/ban")
@RestController
public class BanController {

	private final static Logger logger = LoggerFactory.getLogger(BanController.class);

	@Autowired
	BanService banService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Ban> getAll() {

		List<Ban> bans = banService.findAll();
		
		return bans;	
	}

	@GetMapping(value = "/{banId}")
	@ResponseBody
	public BanDTO getBan(@PathVariable Integer banId) {
		
		return (banService.getBanDTOById(banId));
	}

 	@RequestMapping(value = "/addBan", method = RequestMethod.POST)
	public ResponseEntity<?> addBan(@RequestBody BanDTO banDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = banService.addBan(banDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/bans")
	public ResponseEntity<BanPageDTO> getBans(BanSearchDTO banSearchDTO) {
 
		return banService.getBans(banSearchDTO);
	}	

	@RequestMapping(value = "/updateBan", method = RequestMethod.POST)
	public ResponseEntity<?> updateBan(@RequestBody BanDTO banDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = banService.updateBan(banDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
