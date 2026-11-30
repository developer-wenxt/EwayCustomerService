package com.maan.eway.service.impl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.maan.eway.common.service.PrintReqService;

@Service
public class PrintReqServiceImpl implements PrintReqService {

	private static final Logger log = LogManager.getLogger(PrintReqServiceImpl.class);
	private final ObjectMapper mapper = new ObjectMapper();

	@Override
	public String reqPrint(Object response) {
		try {
			String resp = mapper.writeValueAsString(response);
			log.info("Request/Response JSON: {}", resp);
			return resp;
		} catch (Exception e) {
			log.error("Failed to print request/response. Proceeding with next flow.", e);
			return "";
		}
	}
}
