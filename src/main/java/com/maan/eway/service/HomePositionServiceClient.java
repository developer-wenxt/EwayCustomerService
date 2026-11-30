package com.maan.eway.service;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.maan.eway.common.dto.HomePositionDto;

@FeignClient(name = "EwayHomePositionService")
public interface HomePositionServiceClient {

	@PostMapping("/home/getHomePositionByQuoteNo")
	HomePositionDto getHomePositionByQuoteNo(@RequestBody String quoteNo);

	@PostMapping("/home/getHomePositionByReferenceNo")
	List<HomePositionDto> getHomePositionByReferenceNo(@RequestBody String referenceNo);

}