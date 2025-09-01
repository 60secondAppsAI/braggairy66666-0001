package com.braggairy66666.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy66666.domain.Feature;
import com.braggairy66666.dto.FeatureDTO;
import com.braggairy66666.dto.FeatureSearchDTO;
import com.braggairy66666.dto.FeaturePageDTO;
import com.braggairy66666.dto.FeatureConvertCriteriaDTO;
import com.braggairy66666.service.GenericService;
import com.braggairy66666.dto.common.RequestDTO;
import com.braggairy66666.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface FeatureService extends GenericService<Feature, Integer> {

	List<Feature> findAll();

	ResultDTO addFeature(FeatureDTO featureDTO, RequestDTO requestDTO);

	ResultDTO updateFeature(FeatureDTO featureDTO, RequestDTO requestDTO);

    Page<Feature> getAllFeatures(Pageable pageable);

    Page<Feature> getAllFeatures(Specification<Feature> spec, Pageable pageable);

	ResponseEntity<FeaturePageDTO> getFeatures(FeatureSearchDTO featureSearchDTO);
	
	List<FeatureDTO> convertFeaturesToFeatureDTOs(List<Feature> features, FeatureConvertCriteriaDTO convertCriteria);

	FeatureDTO getFeatureDTOById(Integer featureId);







}





