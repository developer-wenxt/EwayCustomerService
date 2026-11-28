package com.maan.eway.service;

import java.util.List;
import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.maan.eway.common.req.SequenceGenerateReq;
import com.maan.eway.workflow.dto.WorkEngine;

@FeignClient(name = "EwayIntegrationService")
public interface IntegrationServiceClient {
	
	 @PostMapping("/integration/createQuotation")
	 List<Map<String, Object>> createQuotation( @RequestBody WorkEngine req);
	           
}
