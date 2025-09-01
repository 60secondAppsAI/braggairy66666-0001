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
import com.braggairy66666.dao.BanDAO;
import com.braggairy66666.domain.Ban;
import com.braggairy66666.dto.BanDTO;
import com.braggairy66666.dto.BanSearchDTO;
import com.braggairy66666.dto.BanPageDTO;
import com.braggairy66666.dto.BanConvertCriteriaDTO;
import com.braggairy66666.dto.common.RequestDTO;
import com.braggairy66666.dto.common.ResultDTO;
import com.braggairy66666.service.BanService;
import com.braggairy66666.util.ControllerUtils;





@Service
public class BanServiceImpl extends GenericServiceImpl<Ban, Integer> implements BanService {

    private final static Logger logger = LoggerFactory.getLogger(BanServiceImpl.class);

	@Autowired
	BanDAO banDao;

	


	@Override
	public GenericDAO<Ban, Integer> getDAO() {
		return (GenericDAO<Ban, Integer>) banDao;
	}
	
	public List<Ban> findAll () {
		List<Ban> bans = banDao.findAll();
		
		return bans;	
		
	}

	public ResultDTO addBan(BanDTO banDTO, RequestDTO requestDTO) {

		Ban ban = new Ban();

		ban.setBanId(banDTO.getBanId());


		ban.setReason(banDTO.getReason());


		ban.setUntilDate(banDTO.getUntilDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		ban = banDao.save(ban);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Ban> getAllBans(Pageable pageable) {
		return banDao.findAll(pageable);
	}

	public Page<Ban> getAllBans(Specification<Ban> spec, Pageable pageable) {
		return banDao.findAll(spec, pageable);
	}

	public ResponseEntity<BanPageDTO> getBans(BanSearchDTO banSearchDTO) {
	
			Integer banId = banSearchDTO.getBanId(); 
 			String reason = banSearchDTO.getReason(); 
   			String sortBy = banSearchDTO.getSortBy();
			String sortOrder = banSearchDTO.getSortOrder();
			String searchQuery = banSearchDTO.getSearchQuery();
			Integer page = banSearchDTO.getPage();
			Integer size = banSearchDTO.getSize();

	        Specification<Ban> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, banId, "banId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, reason, "reason"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("reason")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Ban> bans = this.getAllBans(spec, pageable);
		
		//System.out.println(String.valueOf(bans.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(bans.getTotalPages()));
		
		List<Ban> bansList = bans.getContent();
		
		BanConvertCriteriaDTO convertCriteria = new BanConvertCriteriaDTO();
		List<BanDTO> banDTOs = this.convertBansToBanDTOs(bansList,convertCriteria);
		
		BanPageDTO banPageDTO = new BanPageDTO();
		banPageDTO.setBans(banDTOs);
		banPageDTO.setTotalElements(bans.getTotalElements());
		return ResponseEntity.ok(banPageDTO);
	}

	public List<BanDTO> convertBansToBanDTOs(List<Ban> bans, BanConvertCriteriaDTO convertCriteria) {
		
		List<BanDTO> banDTOs = new ArrayList<BanDTO>();
		
		for (Ban ban : bans) {
			banDTOs.add(convertBanToBanDTO(ban,convertCriteria));
		}
		
		return banDTOs;

	}
	
	public BanDTO convertBanToBanDTO(Ban ban, BanConvertCriteriaDTO convertCriteria) {
		
		BanDTO banDTO = new BanDTO();
		
		banDTO.setBanId(ban.getBanId());

	
		banDTO.setReason(ban.getReason());

	
		banDTO.setUntilDate(ban.getUntilDate());

	

		
		return banDTO;
	}

	public ResultDTO updateBan(BanDTO banDTO, RequestDTO requestDTO) {
		
		Ban ban = banDao.getById(banDTO.getBanId());

		ban.setBanId(ControllerUtils.setValue(ban.getBanId(), banDTO.getBanId()));

		ban.setReason(ControllerUtils.setValue(ban.getReason(), banDTO.getReason()));

		ban.setUntilDate(ControllerUtils.setValue(ban.getUntilDate(), banDTO.getUntilDate()));



        ban = banDao.save(ban);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public BanDTO getBanDTOById(Integer banId) {
	
		Ban ban = banDao.getById(banId);
			
		
		BanConvertCriteriaDTO convertCriteria = new BanConvertCriteriaDTO();
		return(this.convertBanToBanDTO(ban,convertCriteria));
	}







}
