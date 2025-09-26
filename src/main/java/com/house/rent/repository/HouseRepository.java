package com.house.rent.repository;

import com.house.rent.model.House;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface HouseRepository extends MongoRepository<House, String> {
    Optional<House> findByHouseNo(String houseNo);
}

