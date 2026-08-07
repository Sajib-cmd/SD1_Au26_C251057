package com.iiuc.api.transport.service;

import com.iiuc.api.transport.model.TransportBus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Service Layer — TransportBusService.java
 * Contains all business logic for managing transport buses.
 * Uses in-memory ArrayList as data storage (no database required).
 *
 * Supports full CRUD:
 *   - addBus()       → Create
 *   - getAllBuses()  → Read all
 *   - getBusById()   → Read one
 *   - updateBus()    → Update
 *   - deleteBus()    → Delete
 */
@Service
public class TransportBusService {

    // In-memory storage: data lives in JVM RAM (lost when app stops)
    private List<TransportBus> busList = new ArrayList<>();

    // Auto-incrementing ID — starts at 701
    private Long nextId = 701L;

    // ── CREATE ──────────────────────────────────────────────────────────────
    public TransportBus addBus(TransportBus bus) {
        bus.setId(nextId++);   // assign ID before saving
        busList.add(bus);
        return bus;
    }

    // ── READ ALL ────────────────────────────────────────────────────────────
    public List<TransportBus> getAllBuses() {
        return busList;
    }

    // ── READ ONE ────────────────────────────────────────────────────────────
    public TransportBus getBusById(Long id) {
        return busList.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // ── UPDATE ──────────────────────────────────────────────────────────────
    public TransportBus updateBus(Long id, TransportBus updated) {
        TransportBus existing = getBusById(id);

        if (existing != null) {
            // Existing fields
            existing.setBusNumber(updated.getBusNumber());
            existing.setRouteName(updated.getRouteName());
            existing.setDriverName(updated.getDriverName());
            existing.setCapacity(updated.getCapacity());
            existing.setSchedule(updated.getSchedule());
            existing.setSemester(updated.getSemester());

            // New fields
            existing.setStatus(updated.getStatus());
            existing.setDriverPhone(updated.getDriverPhone());
            existing.setHelperName(updated.getHelperName());
            existing.setArrivalTime(updated.getArrivalTime());
            existing.setDepartureTime(updated.getDepartureTime());
            existing.setRegistrationExpiry(updated.getRegistrationExpiry());
        }

        return existing; // returns null if not found
    }

    // ── DELETE ──────────────────────────────────────────────────────────────
    public boolean deleteBus(Long id) {
        return busList.removeIf(b -> b.getId().equals(id));
    }

    // ── SEARCH BY ROUTE ─────────────────────────────────────────────────────
    public List<TransportBus> getBusesByRoute(String routeName) {
        List<TransportBus> result = new ArrayList<>();

        for (TransportBus b : busList) {
            if (b.getRouteName().equalsIgnoreCase(routeName)) {
                result.add(b);
            }
        }

        return result;
    }

    // ── SEARCH BY SEMESTER ──────────────────────────────────────────────────
    public List<TransportBus> getBusesBySemester(String semester) {
        List<TransportBus> result = new ArrayList<>();

        for (TransportBus b : busList) {
            if (b.getSemester().equalsIgnoreCase(semester)) {
                result.add(b);
            }
        }

        return result;
    }

    // ── SEARCH BY STATUS ────────────────────────────────────────────────────
    public List<TransportBus> getBusesByStatus(String status) {
        List<TransportBus> result = new ArrayList<>();

        for (TransportBus b : busList) {
            if (b.getStatus().equalsIgnoreCase(status)) {
                result.add(b);
            }
        }

        return result;
    }

    // ── SEARCH BY DRIVER NAME ───────────────────────────────────────────────
    public List<TransportBus> getBusesByDriver(String driverName) {
        List<TransportBus> result = new ArrayList<>();

        for (TransportBus b : busList) {
            if (b.getDriverName().equalsIgnoreCase(driverName)) {
                result.add(b);
            }
        }

        return result;
    }
}