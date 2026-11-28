package com.maan.eway.service;

import java.util.List;

import com.maan.eway.req.EserviceCustomerSaveReq;
import com.maan.eway.req.GetCustomerDetailsReq;
import com.maan.eway.res.CustomerDetailsGetRes;
import com.maan.eway.common.res.SuccessRes;

public interface EserviceCustomerHandler {
    List<String> validateCustomerDetails(EserviceCustomerSaveReq req);
    CustomerDetailsGetRes getCustomerDetails(GetCustomerDetailsReq req);
    SuccessRes saveCustomerDetails(EserviceCustomerSaveReq req);
}
