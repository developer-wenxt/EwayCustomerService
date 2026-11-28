package com.maan.eway.service;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.maan.eway.common.dto.ListItemValueDto;
import com.maan.eway.common.dto.RegionMasterDto;
import com.maan.eway.common.dto.StateMasterDto;
import com.maan.eway.common.req.SequenceGenerateReq;

@FeignClient(name = "EwayMasterService")
public interface MasterServiceClient {

	@PostMapping("/master/generateSequence")
    String generateSequence(@RequestBody SequenceGenerateReq req);
	
	 @PostMapping("/master/getRegionByCountryAndRegionCode")
	    RegionMasterDto getRegionByCountryAndRegionCode(
	            @RequestBody String countryId, String stateCode);
	 
	 @PostMapping("/master/getStateByCountryAndStateCode")
	    StateMasterDto getStateByCountryAndStateCode(
	            @RequestBody String stateCode, String countryId,String RegionCode);
	 
	 @PostMapping("/master/getItemValueByItemType")
	    ListItemValueDto getItemValueByItemType(
	            @RequestBody String itemType, String itemCode,String CompanyId);
	 
	 @PostMapping("/master/getListItem")
	    String getListItem(
	            @RequestBody String insuranceId , String branchCode, String itemType, String itemCode);
	 
	 @PostMapping("/master/getListItemLocal")
	 Map<String,String> getListItemLocal(
	            @RequestBody String insuranceId , String branchCode, String itemType, String itemCode);
	 
	 @PostMapping("/master/getByOccupationIdDesc")
	 Map<String,String> getByOccupationIdDesc(
	            @RequestBody String occupationId, String insuranceId, String productId , String branchCode);
	 
	 @PostMapping("/master/getByOccupationId")
	 String getByOccupationId(
	            @RequestBody String occupationId, String insuranceId, String productId , String branchCode);
}
