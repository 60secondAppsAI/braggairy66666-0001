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
import com.braggairy66666.dao.FeatureDAO;
import com.braggairy66666.domain.Feature;
import com.braggairy66666.dto.FeatureDTO;
import com.braggairy66666.dto.FeatureSearchDTO;
import com.braggairy66666.dto.FeaturePageDTO;
import com.braggairy66666.dto.FeatureConvertCriteriaDTO;
import com.braggairy66666.dto.common.RequestDTO;
import com.braggairy66666.dto.common.ResultDTO;
import com.braggairy66666.service.FeatureService;
import com.braggairy66666.util.ControllerUtils;





@Service
public class FeatureServiceImpl extends GenericServiceImpl<Feature, Integer> implements FeatureService {

    private final static Logger logger = LoggerFactory.getLogger(FeatureServiceImpl.class);

	@Autowired
	FeatureDAO featureDao;

	


	@Override
	public GenericDAO<Feature, Integer> getDAO() {
		return (GenericDAO<Feature, Integer>) featureDao;
	}
	
	public List<Feature> findAll () {
		List<Feature> features = featureDao.findAll();
		
		return features;	
		
	}

	public ResultDTO addFeature(FeatureDTO featureDTO, RequestDTO requestDTO) {

		Feature feature = new Feature();

		feature.setFeatureId(featureDTO.getFeatureId());


		feature.setTitle(featureDTO.getTitle());


		feature.setDescription(featureDTO.getDescription());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		feature = featureDao.save(feature);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Feature> getAllFeatures(Pageable pageable) {
		return featureDao.findAll(pageable);
	}

	public Page<Feature> getAllFeatures(Specification<Feature> spec, Pageable pageable) {
		return featureDao.findAll(spec, pageable);
	}

	public ResponseEntity<FeaturePageDTO> getFeatures(FeatureSearchDTO featureSearchDTO) {
	
			Integer featureId = featureSearchDTO.getFeatureId(); 
 			String title = featureSearchDTO.getTitle(); 
 			String description = featureSearchDTO.getDescription(); 
 			String sortBy = featureSearchDTO.getSortBy();
			String sortOrder = featureSearchDTO.getSortOrder();
			String searchQuery = featureSearchDTO.getSearchQuery();
			Integer page = featureSearchDTO.getPage();
			Integer size = featureSearchDTO.getSize();

	        Specification<Feature> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, featureId, "featureId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, title, "title"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("title")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Feature> features = this.getAllFeatures(spec, pageable);
		
		//System.out.println(String.valueOf(features.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(features.getTotalPages()));
		
		List<Feature> featuresList = features.getContent();
		
		FeatureConvertCriteriaDTO convertCriteria = new FeatureConvertCriteriaDTO();
		List<FeatureDTO> featureDTOs = this.convertFeaturesToFeatureDTOs(featuresList,convertCriteria);
		
		FeaturePageDTO featurePageDTO = new FeaturePageDTO();
		featurePageDTO.setFeatures(featureDTOs);
		featurePageDTO.setTotalElements(features.getTotalElements());
		return ResponseEntity.ok(featurePageDTO);
	}

	public List<FeatureDTO> convertFeaturesToFeatureDTOs(List<Feature> features, FeatureConvertCriteriaDTO convertCriteria) {
		
		List<FeatureDTO> featureDTOs = new ArrayList<FeatureDTO>();
		
		for (Feature feature : features) {
			featureDTOs.add(convertFeatureToFeatureDTO(feature,convertCriteria));
		}
		
		return featureDTOs;

	}
	
	public FeatureDTO convertFeatureToFeatureDTO(Feature feature, FeatureConvertCriteriaDTO convertCriteria) {
		
		FeatureDTO featureDTO = new FeatureDTO();
		
		featureDTO.setFeatureId(feature.getFeatureId());

	
		featureDTO.setTitle(feature.getTitle());

	
		featureDTO.setDescription(feature.getDescription());

	

		
		return featureDTO;
	}

	public ResultDTO updateFeature(FeatureDTO featureDTO, RequestDTO requestDTO) {
		
		Feature feature = featureDao.getById(featureDTO.getFeatureId());

		feature.setFeatureId(ControllerUtils.setValue(feature.getFeatureId(), featureDTO.getFeatureId()));

		feature.setTitle(ControllerUtils.setValue(feature.getTitle(), featureDTO.getTitle()));

		feature.setDescription(ControllerUtils.setValue(feature.getDescription(), featureDTO.getDescription()));



        feature = featureDao.save(feature);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public FeatureDTO getFeatureDTOById(Integer featureId) {
	
		Feature feature = featureDao.getById(featureId);
			
		
		FeatureConvertCriteriaDTO convertCriteria = new FeatureConvertCriteriaDTO();
		return(this.convertFeatureToFeatureDTO(feature,convertCriteria));
	}







}
