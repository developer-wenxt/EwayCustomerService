package com.maan.eway.service.impl;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.maan.eway.common.dto.EserviceCustomerDetailsDto;
import com.maan.eway.common.dto.PersonalInfoDto;
import com.maan.eway.entity.EserviceCustomerDetails;
import com.maan.eway.entity.PersonalInfo;
import com.maan.eway.repository.EserviceCustomerDetailsRepository;
import com.maan.eway.repository.PersonalInfoRepository;
import com.maan.eway.service.CustomerClientCallService;

@Service
public class CustomerClientCallServiceImpl implements CustomerClientCallService{
	
	@Autowired
	private EserviceCustomerDetailsRepository cusRepo;
	
	@Autowired
	private PersonalInfoRepository personalInfoRepo;

	@Override
	public EserviceCustomerDetailsDto getCustomerDetailsByReferenceNo(String cusRefNo) {
		EserviceCustomerDetailsDto res = new EserviceCustomerDetailsDto();
		try{
			EserviceCustomerDetails cusDetails = cusRepo.findByCustomerReferenceNo(cusRefNo);
			
			 if (cusDetails != null) {
			        BeanUtils.copyProperties(cusDetails, res);
			        
			        return res;
			    }
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public PersonalInfoDto getCustomerDetailsByCustomerId(String customerId) {
		PersonalInfoDto res = new PersonalInfoDto();
		
		try {
			PersonalInfo cusDetails = personalInfoRepo.findByCustomerId(customerId);
			if (cusDetails != null) {
		        BeanUtils.copyProperties(cusDetails, res);
		        
		        return res;
		    }
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
