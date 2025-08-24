package dev.up2up.demospringbootgis.controller;

import dev.up2up.demospringbootgis.dto.CreateMyLocationRequest;
import dev.up2up.demospringbootgis.model.MyLocation;
import dev.up2up.demospringbootgis.service.MyLocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/my-locations")
@RequiredArgsConstructor
public class MyLocationController {

    private final MyLocationService myLocationService;

    @GetMapping
    public List<MyLocation> getAllMyLocations() {
        return myLocationService.findAll();
    }

    @PostMapping
    public MyLocation createMyLocation(@RequestBody CreateMyLocationRequest request) {
        return myLocationService.create(request);
    }

    @DeleteMapping("/{id}")
    public void deleteMyLocation(@PathVariable Long id) {
        myLocationService.delete(id);
    }
}
