// src/main/java/com/example/parking/service/ParkingService.java
package com.example.test.service;

import com.example.test.dto.*;
import com.example.test.enums.*;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

public class ParkingService {
    private final InMemoryStore store;
    private final PricingStrategy pricing;

    public ParkingService(InMemoryStore store) {
        this.store = store;
        this.pricing = new FlatHourlyPricing(20.0, 30.0); // tweak as needed
    }

    public Ticket createTicket(String vehicleNo, VehicleType vt, long entryGateId, String idempotencyKey) {
        if (vehicleNo == null || vehicleNo.isEmpty()) throw new IllegalArgumentException("vehicleNumber required");
        if (vt == null) throw new IllegalArgumentException("vehicleType required");

        Gate g = store.gates.get(entryGateId);
        if (g == null || g.getType() != GateType.ENTRY) throw new IllegalArgumentException("invalid entry gate");

        // Idempotency
        if (idempotencyKey != null) {
            Long existing = store.idempotencyIndex.get(idempotencyKey);
            if (existing != null) return store.tickets.get(existing);
        }

        // Deny if already parked
        Long open = store.openTicketByVehicle.get(vehicleNo);
        if (open != null) return store.tickets.get(open);

        // Find a free spot of the same type
        SpotType need = SpotType.valueOf(vt.name());
        List<Spot> free = store.findFree(need);
        if (free.isEmpty()) throw new IllegalStateException("No spot available");

        Spot chosen = free.get(0);
        chosen.setStatus(SpotStatus.OCCUPIED);
        chosen.setVehicleNumber(vehicleNo);

        long tid = store.nextTicketId();
        Ticket t = new Ticket(tid, vehicleNo, vt, chosen.getSpotId(), entryGateId, Instant.now(), TicketStatus.OPEN, idempotencyKey);
        store.tickets.put(tid, t);
        store.openTicketByVehicle.put(vehicleNo, tid);
        if (idempotencyKey != null) store.idempotencyIndex.put(idempotencyKey, tid);
        return t;
    }

    public Payment exitAndPay(long ticketId, long exitGateId, PaymentMode mode) {
        Ticket t = store.tickets.get(ticketId);
        if (t == null || t.getStatus() != TicketStatus.OPEN) throw new IllegalArgumentException("open ticket required");

        Gate g = store.gates.get(exitGateId);
        if (g == null || g.getType() != GateType.EXIT) throw new IllegalArgumentException("invalid exit gate");

        Instant now = Instant.now();
        double amount = pricing.computeAmount(Duration.between(t.getEntryTimeUtc(), now));

        long pid = store.nextPaymentId();
        Payment p = new Payment(pid, t.getTicketId(), exitGateId, amount, mode, PaymentStatus.SUCCESS, now);
        store.payments.put(pid, p);

        // free spot & close ticket
        Spot s = store.spots.get(t.getSpotId());
        s.setStatus(SpotStatus.FREE);
        s.setVehicleNumber(null);

        t.setStatus(TicketStatus.CLOSED);
        store.openTicketByVehicle.remove(t.getVehicleNumber());
        return p;
    }

    public Ticket getTicket(long ticketId) { return store.tickets.get(ticketId); }

    public List<Spot> listSpots(SpotType type, SpotStatus status) {
        java.util.ArrayList<Spot> out = new java.util.ArrayList<Spot>();
        for (Spot s : store.spots.values()) {
            if ((type == null || s.getType() == type) && (status == null || s.getStatus() == status)) {
                out.add(s);
            }
        }
        return out;
    }
}
