package com.subtringfoodie.restaurant.restaurant_service.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "restaurant")
@Data
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String name;

    private String address;

    private String phoneNo;

    @ElementCollection
    private List<String> pictures = new ArrayList<>();

    private Boolean open = false;

    private LocalTime openTime;

    private LocalTime closeTime;

    @Lob
    private String aboutRestaurant;
}
