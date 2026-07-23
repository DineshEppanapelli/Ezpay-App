package com.hcl.ezpay.service;

import java.util.List;

import com.hcl.ezpay.entity.BillEntity;

public interface BillService {


    String addBill(BillEntity bill);


    List<BillEntity> getBills(String userId);


    String payBill(Long billId,long pin);


    String updateBill(BillEntity bill);


}
 