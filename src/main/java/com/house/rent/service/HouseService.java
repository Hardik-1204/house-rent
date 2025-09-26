package com.house.rent.service;

import com.house.rent.model.House;

import java.util.List;
import java.util.Optional;

public interface HouseService {
    House saveHouse(House house);
    List<House> getAllHouses();
    Optional<House> getHouseByNumber(String houseNo);
}
