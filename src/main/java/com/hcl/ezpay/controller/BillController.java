package com.hcl.ezpay.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.ezpay.entity.BillEntity;
import com.hcl.ezpay.service.BillService;

@RestController

@RequestMapping("/bill")

@CrossOrigin("*")

public class BillController {


    @Autowired

    private BillService billService;


    @PostMapping("/add")

    public String addBill(

            @RequestBody BillEntity bill) {


        return billService.addBill(bill);

    }


    @GetMapping("/user/{userId}")

    public List<BillEntity> getBills(

            @PathVariable String userId) {


        return billService.getBills(userId);

    }


    @PutMapping("/pay/{billId}/{pin}")

    public String payBill(

            @PathVariable Long billId,

            @PathVariable Integer pin) {


        return billService.payBill(

                billId,

                pin

        );

    }


    @PutMapping("/update")

    public String updateBill(

            @RequestBody BillEntity bill) {


        return billService.updateBill(bill);

    }


   


}
 