// src/main/java/com/example/parking/store/InMemoryStore.java
package com.example.test.service;

import com.example.test.dto.*;
import com.example.test.enums.*;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryStore {
    // Core data maps
    public final Map<Long, Floor>   floors   = new ConcurrentHashMap<>();
    public final Map<Long, Gate>    gates    = new ConcurrentHashMap<>();
    public final Map<Long, Spot>    spots    = new ConcurrentHashMap<>();
    public final Map<Long, Ticket>  tickets  = new ConcurrentHashMap<>();
    public final Map<Long, Payment> payments = new ConcurrentHashMap<>();

    // Fast lookups
    public final Map<String, Long> openTicketByVehicle = new ConcurrentHashMap<>(); // vehicleNo -> ticketId
    public final Map<String, Long> idempotencyIndex    = new ConcurrentHashMap<>(); // idempotencyKey -> ticketId

    // Simple ID sequences
    private long floorSeq = 0, gateSeq = 0, spotSeq = 0, ticketSeq = 0, paymentSeq = 0;

    public synchronized long nextFloorId()  { return ++floorSeq; }
    public synchronized long nextGateId()   { return ++gateSeq; }
    public synchronized long nextSpotId()   { return ++spotSeq; }
    public synchronized long nextTicketId() { return ++ticketSeq; }
    public synchronized long nextPaymentId(){ return ++paymentSeq; }

    /** Returns FREE spots of a given type, sorted by floorId then spotId. */
    public List<Spot> findFree(SpotType type) {
        List<Spot> list = new ArrayList<>();
        for (Spot s : spots.values()) {
            if (s.getType() == type && s.getStatus() == SpotStatus.FREE) {
                list.add(s);
            }
        }
        list.sort(Comparator.comparing(Spot::getFloorId).thenComparing(Spot::getSpotId));
        return list;
    }
}
