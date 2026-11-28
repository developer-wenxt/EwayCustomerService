package com.maan.eway.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.maan.eway.common.dto.EserviceCustomerDetailsDto;
import com.maan.eway.common.dto.PersonalInfoDto;
import com.maan.eway.service.CustomerClientCallService;

@RestController
@RequestMapping("/customer")
public class CustomerClientCallController {
	
	@Autowired
	private CustomerClientCallService CustomerClientCallService;
	
	@PostMapping("/getCustomerDetailsByReferenceNo")
	public EserviceCustomerDetailsDto getCustomerDetailsByReferenceNo(@RequestBody String req) {
		
		EserviceCustomerDetailsDto res = CustomerClientCallService.getCustomerDetailsByReferenceNo(req);
		return res;
	}
	
	@PostMapping("/getCustomerDetailsByReferenceNo")
	public PersonalInfoDto getCustomerDetailsByCustomerId(@RequestBody String customerId) {
		
		PersonalInfoDto res = CustomerClientCallService.getCustomerDetailsByCustomerId(customerId);
		return res;
	}


}
