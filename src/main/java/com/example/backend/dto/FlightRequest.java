package com.example.backend.dto;

public class FlightRequest {
    private Long carrierId;
    private String origin;
    private String destination;
    private int airFare;
    private int economySeats;
    private int businessSeats;
    private int executiveSeats;

    // Getters and Setters
    public Long getCarrierId() {
        return carrierId;
    }

    public void setCarrierId(Long carrierId) {
        this.carrierId = carrierId;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getAirFare() {
        return airFare;
    }

    public void setAirFare(int airFare) {
        this.airFare = airFare;
    }

    public int getEconomySeats() {
        return economySeats;
    }

    public void setEconomySeats(int economySeats) {
        this.economySeats = economySeats;
    }

    public int getBusinessSeats() {
        return businessSeats;
    }

    public void setBusinessSeats(int businessSeats) {
        this.businessSeats = businessSeats;
    }

    public int getExecutiveSeats() {
        return executiveSeats;
    }

    public void setExecutiveSeats(int executiveSeats) {
        this.executiveSeats = executiveSeats;
    }
}
