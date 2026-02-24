package com.otelko.gosti.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "rooms")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "hotel_id")
    private Hotel hotel;

    private String type;
    private Integer beds;
    private BigDecimal pricePerNight;

    public Room() {}

    public Room(Long id   ,String type, Integer beds, BigDecimal pricePerNight) {
        this.id = id;
        this.type = type;
        this.beds = beds;
        this.pricePerNight = pricePerNight;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Hotel getHotel() { return hotel; }
    public void setHotel(Hotel hotel) { this.hotel = hotel; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Integer getBeds() { return beds; }
    public void setBeds(Integer beds) { this.beds = beds; }
    public BigDecimal getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(BigDecimal pricePerNight) { this.pricePerNight = pricePerNight; }
}