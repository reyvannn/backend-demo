package com.backend.demo.service;

import com.backend.demo.model.Travel;
import java.util.List;

public interface TravelService {
    List<Travel> getAllTravel();
    Travel getTravelById(Long id);
    List<Travel> getAllTravelByAlamat(String alamat);
    Travel createTravel(Travel travel);
    Travel updateTravel(Long id, Travel travel);
    void deleteTravel(Long id);
}