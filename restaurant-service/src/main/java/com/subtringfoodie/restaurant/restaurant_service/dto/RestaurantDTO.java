package com.subtringfoodie.restaurant.restaurant_service.dto;

import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantDTO {

    private String id;

    private String name;

    private String address;

    private String phoneNo;

    private List<String> pictures = new ArrayList<>();

    private Boolean open = false;

    private LocalTime openTime;

    private LocalTime closeTime;


    private String aboutRestaurant;
}
