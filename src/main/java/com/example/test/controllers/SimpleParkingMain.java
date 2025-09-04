// src/main/java/com/example/parking/demo/SimpleParkingMain.java
package com.example.test.controllers;

import com.example.test.dto.*;
import com.example.test.enums.*;
import com.example.test.service.InMemoryStore;
import com.example.test.service.ParkingService;

public class SimpleParkingMain {

    public static void main(String[] args) {
        InMemoryStore store = new InMemoryStore();

        long floorId = store.nextFloorId();
        store.floors.put(floorId, new Floor(floorId, "G-1"));

        long entryGateId = store.nextGateId();
        store.gates.put(entryGateId, new Gate(entryGateId, GateType.ENTRY, "E1"));

        long exitGateId = store.nextGateId();
        store.gates.put(exitGateId, new Gate(exitGateId, GateType.EXIT, "X1"));

        // Add a few spots
        long s1 = store.nextSpotId();
        store.spots.put(s1, new Spot(s1, floorId, SpotType.CAR, SpotStatus.FREE, null));
        long s2 = store.nextSpotId();
        store.spots.put(s2, new Spot(s2, floorId, SpotType.CAR, SpotStatus.FREE, null));
        long s3 = store.nextSpotId();
        store.spots.put(s3, new Spot(s3, floorId, SpotType.BIKE, SpotStatus.FREE, null));
        long s4 = store.nextSpotId();
        store.spots.put(s4, new Spot(s4, floorId, SpotType.TRUCK, SpotStatus.FREE, null));

        // ---- Use the real service exactly like your controller would ----
        ParkingService svc = new ParkingService(store);

        // Step 1: Entry — create ticket (allocates best-fit spot)
        Ticket t = svc.createTicket("KA01AB1234", VehicleType.CAR, entryGateId, "psvm-demo-1");
        System.out.println("Ticket created: id=" + t.getTicketId()
                + ", spotId=" + t.getSpotId()
                + ", entryTime=" + t.getEntryTimeUtc());

        // Optional: simulate dwell time
        try {
            Thread.sleep(1500);
        } catch (InterruptedException ignored) {
        }

        // Step 2: Exit — compute fee & pay (frees spot, closes ticket)
        Payment p = svc.exitAndPay(t.getTicketId(), exitGateId, PaymentMode.UPI);
        System.out.println("Payment: id=" + p.getPaymentId()
                + ", amount=" + p.getAmount()
                + ", mode=" + p.getMode()
                + ", status=" + p.getStatus());

        // Step 3: Quick spot summary
        int freeCars = 0, occCars = 0;
        for (Spot s : store.spots.values()) {
            if (s.getType() == SpotType.CAR) {
                if (s.getStatus() == SpotStatus.FREE) freeCars++;
                else occCars++;
            }
        }
        System.out.println("CAR spots -> FREE=" + freeCars + ", OCCUPIED=" + occCars);
    }
}
