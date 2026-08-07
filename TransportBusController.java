package com.iiuc.api.transport.controller;
import com.iiuc.api.transport.model.TransportBus;
import com.iiuc.api.transport.service.TransportBusService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/buses")
public class TransportBusController {

    private final TransportBusService busService;

    public TransportBusController(TransportBusService busService) {
        this.busService = busService;
    }

    @PostMapping
    public TransportBus addBus(@RequestBody TransportBus bus) {
        return busService.addBus(bus);
    }

    @GetMapping
    public List<TransportBus> getAllBuses() {
        return busService.getAllBuses();
    }

    @GetMapping("/{id}")
    public TransportBus getBusById(@PathVariable Long id) {
        return busService.getBusById(id);
    }

    @PutMapping("/{id}")
    public TransportBus updateBus(@PathVariable Long id,
                                  @RequestBody TransportBus bus) {
        return busService.updateBus(id, bus);
    }

    @DeleteMapping("/{id}")
    public String deleteBus(@PathVariable Long id) {
        return busService.deleteBus(id)
                ? "Bus deleted successfully"
                : "Bus not found";
    }

    @GetMapping("/route/{routeName}")
    public List<TransportBus> getBusesByRoute(@PathVariable String routeName) {
        return busService.getBusesByRoute(routeName);
    }

    @GetMapping("/semester/{semester}")
    public List<TransportBus> getBusesBySemester(@PathVariable String semester) {
        return busService.getBusesBySemester(semester);
    }

    @GetMapping("/status/{status}")
    public List<TransportBus> getBusesByStatus(@PathVariable String status) {
        return busService.getBusesByStatus(status);
    }

    @GetMapping("/driver/{driverName}")
    public List<TransportBus> getBusesByDriver(@PathVariable String driverName) {
        return busService.getBusesByDriver(driverName);
    }
}