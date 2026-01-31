package com.subtringfoodie.restaurant.restaurant_service.service;

import com.subtringfoodie.restaurant.restaurant_service.dto.RestaurantDTO;
import com.subtringfoodie.restaurant.restaurant_service.entity.Restaurant;
import com.subtringfoodie.restaurant.restaurant_service.repository.RestaurantRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;



@Service
public class RestaurantServiceImpl implements RestaurantService{

    private RestaurantRepository restroRepo;
    private ModelMapper modelMapper;

    public RestaurantServiceImpl(RestaurantRepository restroRepo, ModelMapper modelMapper) {
        this.restroRepo = restroRepo;
        this.modelMapper = modelMapper;
    }

    @Override
    public RestaurantDTO addRestaurant(RestaurantDTO res) {
        Restaurant entityRestro = modelMapper.map(res, Restaurant.class);
        Restaurant saveRestro = restroRepo.save(entityRestro);
        RestaurantDTO response = modelMapper.map(saveRestro,RestaurantDTO.class);
        return response;
    }

    @Override
    public RestaurantDTO getOneRestaurant(String id) {
        Restaurant res = restroRepo.findById(id).orElseThrow(()-> new RuntimeException("Restaurant with this Id is not Found !"));
        return modelMapper.map(res, RestaurantDTO.class);
    }

    @Override
    public Page<RestaurantDTO> getALlRestaurant(Pageable pageable) {
        Page<Restaurant> response = restroRepo.findAll(pageable);
       return response.map(x -> modelMapper.map(x, RestaurantDTO.class));
    }

    @Override
    public RestaurantDTO updateRestaurant(RestaurantDTO res, String Id) {
        Restaurant restaurant = new Restaurant();

        restaurant.setId(Id);
        restaurant.setOpen(res.getOpen());
        restaurant.setName(res.getName());
        restaurant.setAboutRestaurant(res.getAboutRestaurant());
        restaurant.setAddress(res.getAddress());
        restaurant.setCloseTime(res.getCloseTime());
        restaurant.setPictures(res.getPictures());
        restaurant.setPhoneNo(res.getPhoneNo());

        Restaurant updateRes = restroRepo.save(restaurant);
        return modelMapper.map(updateRes, RestaurantDTO.class);
    }

    @Override
    public void delRestro(String Id) {
        Restaurant res = restroRepo.findById(Id).orElseThrow(() -> new RuntimeException("Restaurant with this Id Not Found !"));
        restroRepo.deleteById(Id);
    }
}
