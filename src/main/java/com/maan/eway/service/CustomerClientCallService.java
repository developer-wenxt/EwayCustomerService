package com.maan.eway.service;

import com.maan.eway.common.dto.EserviceCustomerDetailsDto;
import com.maan.eway.common.dto.PersonalInfoDto;

public interface CustomerClientCallService {

	EserviceCustomerDetailsDto getCustomerDetailsByReferenceNo(String req);

	PersonalInfoDto getCustomerDetailsByCustomerId(String customerId);

}
