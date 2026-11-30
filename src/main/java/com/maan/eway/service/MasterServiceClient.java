package com.maan.eway.service;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.maan.eway.common.dto.ListItemValueDto;
import com.maan.eway.common.dto.RegionMasterDto;
import com.maan.eway.common.dto.StateMasterDto;
import com.maan.eway.common.req.SequenceGenerateReq;

@FeignClient(name = "EwayMasterService")
public interface MasterServiceClient {

	@PostMapping("/master/generateSequence")
	String generateSequence(@RequestBody SequenceGenerateReq req);

	@PostMapping("/master/getRegionByCountryAndRegionCode")
	RegionMasterDto getRegionByCountryAndRegionCode(@RequestBody String countryId,
			@RequestParam("stateCode") String stateCode);

	@PostMapping("/master/getStateByCountryAndStateCode")
	StateMasterDto getStateByCountryAndStateCode(@RequestBody String stateCode,
			@RequestParam("countryId") String countryId, @RequestParam("regionCode") String regionCode);

	@PostMapping("/master/getItemValueByItemType")
	ListItemValueDto getItemValueByItemType(@RequestBody String itemType, @RequestParam("itemCode") String itemCode,
			@RequestParam("companyId") String companyId);

	@PostMapping("/master/getListItem")
	String getListItem(@RequestBody String insuranceId, @RequestParam("branchCode") String branchCode,
			@RequestParam("itemType") String itemType, @RequestParam("itemCode") String itemCode);

	@PostMapping("/master/getListItemLocal")
	Map<String, String> getListItemLocal(@RequestBody String insuranceId, @RequestParam("branchCode") String branchCode,
			@RequestParam("itemType") String itemType, @RequestParam("itemCode") String itemCode);

	@PostMapping("/master/getByOccupationIdDesc")
	Map<String, String> getByOccupationIdDesc(@RequestBody String occupationId,
			@RequestParam("insuranceId") String insuranceId, @RequestParam("productId") String productId,
			@RequestParam("branchCode") String branchCode);

	@PostMapping("/master/getByOccupationId")
	String getByOccupationId(@RequestBody String occupationId, @RequestParam("insuranceId") String insuranceId,
			@RequestParam("productId") String productId, @RequestParam("branchCode") String branchCode);
}