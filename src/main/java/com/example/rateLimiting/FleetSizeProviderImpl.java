package com.example.rateLimiting;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
public class FleetSizeProviderImpl implements FleetSizeProvider {

    private final OracleMemberShipProvider oracleMemberShipProvider;

    @Override
    public int getActiveFleetSize() {
        return oracleMemberShipProvider.getActiveFleetSize() > 0
                ? oracleMemberShipProvider.getActiveFleetSize()
                : 1;
    }
}
