package com.yatracost.service;

import com.yatracost.model.TripRequest;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class TripService {

  public Map<String, Double> calculate(TripRequest t) {
    double fuelCost = (t.distance / t.mileage) * t.fuelPrice;
    double tollCost = t.distance * t.tollPerKm;
    int rooms = (int)Math.ceil((double)t.travellers / t.peoplePerRoom);
    double stayCost = rooms * t.nights * t.hotelRate;
    double foodCost = t.travellers * t.nights * t.foodPerPerson;
    double total = fuelCost + tollCost + stayCost + foodCost + t.extras;

    Map<String, Double> res = new HashMap<>();
    res.put("fuelCost", fuelCost);
    res.put("tollCost", tollCost);
    res.put("stayCost", stayCost);
    res.put("foodCost", foodCost);
    res.put("total", total);
    res.put("perPerson", total / t.travellers);
    return res;
  }
}