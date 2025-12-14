package com.yatracost.controller;

import com.yatracost.model.TripRequest;
import com.yatracost.service.TripService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@CrossOrigin
@RequestMapping("/api/trip")
public class TripController {

  private final TripService service;

  public TripController(TripService service) {
    this.service = service;
  }

  @PostMapping("/calculate")
  public Map<String, Double> calculate(@RequestBody TripRequest req) {
    return service.calculate(req);
  }

  @GetMapping("/test")
  public String test() {
    return "Trip Backend Working";
  }
}