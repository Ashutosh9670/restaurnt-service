package com.subtringfoodie.restaurant.restaurant_service.controller;

import com.subtringfoodie.restaurant.restaurant_service.dto.RestaurantDTO;
import com.subtringfoodie.restaurant.restaurant_service.service.RestaurantService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/restaurant/api/v1")
public class RestaurantController {

    private RestaurantService resServ;

    public RestaurantController(RestaurantService resServ) {
        this.resServ = resServ;
    }


    @PostMapping("/add")
    public ResponseEntity<RestaurantDTO> add(@RequestBody RestaurantDTO res) {
       return new ResponseEntity<>(resServ.addRestaurant(res), HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<Page<RestaurantDTO>> getAll(
            @RequestParam(value = "page", required = false, defaultValue = "0") int page,
            @RequestParam(value = "size", required = false,defaultValue = "10") int size,
            @RequestParam(value = "sortBy", required = false, defaultValue = "name") String sortBy,
            @RequestParam(value = "sortDir",required = false, defaultValue = "asc") String sortDir
    ){

        Sort sort = sortDir.equalsIgnoreCase("asc")? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return ResponseEntity.ok(resServ.getALlRestaurant(pageable));

    }

    @GetMapping("/id/{id}")
    public ResponseEntity<RestaurantDTO> getSingle(@PathVariable String id){
        RestaurantDTO res = resServ.getOneRestaurant(id);
        return ResponseEntity.ok(res);

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<RestaurantDTO> update(@RequestBody RestaurantDTO resDto, String id){
        return ResponseEntity.ok(resServ.updateRestaurant(resDto, id));
    }

    @DeleteMapping("/del/{id}")
    public String delById(@PathVariable String id){
        resServ.delRestro(id);
        return "Successfully deleted !";
    }
}
