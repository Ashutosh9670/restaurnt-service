package com.subtringfoodie.restaurant.restaurant_service.service;

import com.subtringfoodie.restaurant.restaurant_service.dto.RestaurantDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RestaurantService {

     RestaurantDTO addRestaurant(RestaurantDTO res);

     RestaurantDTO getOneRestaurant(String id);

     Page<RestaurantDTO>getALlRestaurant(Pageable pageable);

     RestaurantDTO updateRestaurant(RestaurantDTO res, String Id );

     void delRestro(String Id);


}
