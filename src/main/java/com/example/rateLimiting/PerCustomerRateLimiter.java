package com.example.rateLimiting;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

@Slf4j
@RequiredArgsConstructor
public final class PerCustomerRateLimiter {

    private static final long TOKEN_EXPIRE_WINDOW = TimeUnit.MINUTES.toNanos(2);

    private final FleetSizeProvider fleetSizeProvider;

    private final RatelimitingService ratelimitingService;

    private final ConcurrentHashMap<String, CustomerState> states = new ConcurrentHashMap<>();

    public boolean tryAcquire(String customerId) {
        CustomerState state = states.computeIfAbsent(customerId, id -> new CustomerState());
        long now = System.nanoTime();

        state.lock.lock();

        try {

            boolean windowElapsed = (state.windStartNanos == 0L) || ((now - state.windStartNanos) > TOKEN_EXPIRE_WINDOW);

            if (windowElapsed) {
                System.out.println("Token is getting compute");
                int limit = Math.max(0, ratelimitingService.getLimit(customerId));
                int fleetSize = Math.max(1, fleetSizeProvider.getActiveFleetSize());
                System.out.println("limit "+ limit + " and fleetsize "+ fleetSize);
                int share = limit / fleetSize;
                System.out.println("Token size after computation "+ share);
                state.remainingToknes = Math.max(0, share);
                state.windStartNanos = now;
            }
            if (state.remainingToknes <= 0) {
                System.out.println("Token is exust so we can not process your request");
                return false;
            }

            if (state.remainingToknes > 0) {
                state.remainingToknes -= 1;
                System.out.println("Customer " + customerId + " granter whole token . Remaining tokens: " + state.remainingToknes);
                return true;
            }
        } finally {
            state.lock.unlock();
        }

        return false;
    }

    public int trackedCustomers() {
        return states.size();
    }


    static final class CustomerState {
        final ReentrantLock lock = new ReentrantLock();
        long windStartNanos = 0L;
        int remainingToknes = 0;
        double carry = 0.0d;
        boolean fractionalUsed = false;
    }
}
