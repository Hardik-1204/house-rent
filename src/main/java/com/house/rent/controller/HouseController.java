package com.house.rent.controller;

import com.house.rent.model.House;
import com.house.rent.service.HouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/houses")
public class HouseController {

    @Autowired
    private HouseService houseService;

    // Insert new house
    @PostMapping
    public House createHouse(@RequestBody House house) {
        return houseService.saveHouse(house);
    }

    // Fetch all houses
    @GetMapping
    public List<House> getAllHouses() {
        return houseService.getAllHouses();
    }

    // Fetch by house number
    @GetMapping("/{houseNo}")
    public Optional<House> getHouseByNumber(@PathVariable String houseNo) {
        return houseService.getHouseByNumber(houseNo);
    }
}
