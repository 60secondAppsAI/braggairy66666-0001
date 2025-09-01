package com.braggairy66666.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy66666.domain.Policy;
import com.braggairy66666.dto.PolicyDTO;
import com.braggairy66666.dto.PolicySearchDTO;
import com.braggairy66666.dto.PolicyPageDTO;
import com.braggairy66666.dto.PolicyConvertCriteriaDTO;
import com.braggairy66666.service.GenericService;
import com.braggairy66666.dto.common.RequestDTO;
import com.braggairy66666.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PolicyService extends GenericService<Policy, Integer> {

	List<Policy> findAll();

	ResultDTO addPolicy(PolicyDTO policyDTO, RequestDTO requestDTO);

	ResultDTO updatePolicy(PolicyDTO policyDTO, RequestDTO requestDTO);

    Page<Policy> getAllPolicys(Pageable pageable);

    Page<Policy> getAllPolicys(Specification<Policy> spec, Pageable pageable);

	ResponseEntity<PolicyPageDTO> getPolicys(PolicySearchDTO policySearchDTO);
	
	List<PolicyDTO> convertPolicysToPolicyDTOs(List<Policy> policys, PolicyConvertCriteriaDTO convertCriteria);

	PolicyDTO getPolicyDTOById(Integer policyId);







}





