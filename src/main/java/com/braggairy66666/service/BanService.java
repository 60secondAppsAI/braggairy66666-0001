package com.braggairy66666.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy66666.domain.Ban;
import com.braggairy66666.dto.BanDTO;
import com.braggairy66666.dto.BanSearchDTO;
import com.braggairy66666.dto.BanPageDTO;
import com.braggairy66666.dto.BanConvertCriteriaDTO;
import com.braggairy66666.service.GenericService;
import com.braggairy66666.dto.common.RequestDTO;
import com.braggairy66666.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface BanService extends GenericService<Ban, Integer> {

	List<Ban> findAll();

	ResultDTO addBan(BanDTO banDTO, RequestDTO requestDTO);

	ResultDTO updateBan(BanDTO banDTO, RequestDTO requestDTO);

    Page<Ban> getAllBans(Pageable pageable);

    Page<Ban> getAllBans(Specification<Ban> spec, Pageable pageable);

	ResponseEntity<BanPageDTO> getBans(BanSearchDTO banSearchDTO);
	
	List<BanDTO> convertBansToBanDTOs(List<Ban> bans, BanConvertCriteriaDTO convertCriteria);

	BanDTO getBanDTOById(Integer banId);







}





