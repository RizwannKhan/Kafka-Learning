package com.delivery_boy.controller;

import com.delivery_boy.config.AppConstants;
import com.delivery_boy.service.KafkaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/location")
public class LocationController {

    private Logger logger = LoggerFactory.getLogger(LocationController.class);

    @Autowired
    private KafkaService kafkaService;

    @PostMapping("/update")
    public ResponseEntity<?> updateLocation() {
        for(int i = 1; i<=1000; i++) {
            kafkaService.updateLocation("(" + Math.round(Math.random() * 100) + ", " + Math.round(Math.random() * 100) + ")");
            logger.info("-----------Location Produced : " + i);
            System.out.println("______________________________________________________");
        }
        //kafkaService.updateLocation("(" + Math.round(Math.random() * 100) + ", " + Math.round(Math.random() * 100) + ")");
        Map<String, String> body = new HashMap<>();
        body.put("Message", "Location Updated");
        return new ResponseEntity<>(body, HttpStatus.OK);
    }
}
