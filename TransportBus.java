package com.iiuc.api.transport.model;

/**
 * Model Layer — TransportBus.java
 * Represents a university transport bus entity with all required attributes.
 * This is the data blueprint (Class) used throughout the API.
 */
public class TransportBus {

    private Long id;                     // Unique identifier (e.g. 701)
    private String busNumber;            // e.g. CTG-1234
    private String routeName;            // e.g. Agrabad Route
    private String driverName;           // e.g. Rahim
    private int capacity;                // e.g. 40
    private String schedule;             // e.g. 7:30 AM
    private String semester;             // e.g. Autumn 2025

    // ── New Attributes ──
    private String status;               // e.g. Active / Inactive
    private String driverPhone;          // e.g. 01711-000000
    private String helperName;           // e.g. Karim
    private String arrivalTime;          // e.g. 8:00 AM
    private String departureTime;        // e.g. 5:00 PM
    private String registrationExpiry;   // e.g. 2026-12-31

    // ── Default Constructor ──
    public TransportBus() {}

    // ── Parameterized Constructor ──
    public TransportBus(Long id, String busNumber, String routeName,
                        String driverName, int capacity,
                        String schedule, String semester,
                        String status, String driverPhone, String helperName,
                        String arrivalTime, String departureTime,
                        String registrationExpiry) {
        this.id                 = id;
        this.busNumber          = busNumber;
        this.routeName          = routeName;
        this.driverName         = driverName;
        this.capacity           = capacity;
        this.schedule           = schedule;
        this.semester           = semester;
        this.status             = status;
        this.driverPhone        = driverPhone;
        this.helperName         = helperName;
        this.arrivalTime        = arrivalTime;
        this.departureTime      = departureTime;
        this.registrationExpiry = registrationExpiry;
    }

    // ── Getters ──
    public Long getId()                       { return id; }
    public String getBusNumber()              { return busNumber; }
    public String getRouteName()              { return routeName; }
    public String getDriverName()             { return driverName; }
    public int getCapacity()                  { return capacity; }
    public String getSchedule()               { return schedule; }
    public String getSemester()               { return semester; }
    public String getStatus()                 { return status; }
    public String getDriverPhone()            { return driverPhone; }
    public String getHelperName()             { return helperName; }
    public String getArrivalTime()            { return arrivalTime; }
    public String getDepartureTime()          { return departureTime; }
    public String getRegistrationExpiry()     { return registrationExpiry; }

    // ── Setters ──
    public void setId(Long id)                            { this.id = id; }
    public void setBusNumber(String busNumber)            { this.busNumber = busNumber; }
    public void setRouteName(String routeName)            { this.routeName = routeName; }
    public void setDriverName(String driverName)          { this.driverName = driverName; }
    public void setCapacity(int capacity)                 { this.capacity = capacity; }
    public void setSchedule(String schedule)              { this.schedule = schedule; }
    public void setSemester(String semester)              { this.semester = semester; }
    public void setStatus(String status)                  { this.status = status; }
    public void setDriverPhone(String driverPhone)        { this.driverPhone = driverPhone; }
    public void setHelperName(String helperName)          { this.helperName = helperName; }
    public void setArrivalTime(String arrivalTime)        { this.arrivalTime = arrivalTime; }
    public void setDepartureTime(String departureTime)    { this.departureTime = departureTime; }
    public void setRegistrationExpiry(String registrationExpiry) { this.registrationExpiry = registrationExpiry; }
}