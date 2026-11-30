package com.maan.eway.service;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.maan.eway.common.dto.LoginMasterDto;

@FeignClient(name = "EwayAuthService")
public interface AuthServiceClient {

	@PostMapping("/auth/getLoginDetailsByLoginId")
	LoginMasterDto getLoginDetailsByLoginId(@RequestBody String loginId);

	@PostMapping("/auth/getLoginDetailsByAgencyCodeAndCompanyId")
	LoginMasterDto getLoginDetailsByAgencyCodeAndCompanyId(@RequestBody String agencyCode,
			@RequestParam("companyId") String companyId);

	@PostMapping("/auth/getLoginDetailsByOaCodeAndCompanyId")
	List<LoginMasterDto> getLoginDetailsByOaCodeAndCompanyId(@RequestBody Integer oaCode,
			@RequestParam("companyId") String companyId);

}