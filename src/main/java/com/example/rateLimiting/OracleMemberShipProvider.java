package com.example.rateLimiting;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;


public class OracleMemberShipProvider {

    public Integer getActiveFleetSize(){
        return 5;
    }
}
