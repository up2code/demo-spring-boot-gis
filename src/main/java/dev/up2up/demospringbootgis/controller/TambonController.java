package dev.up2up.demospringbootgis.controller;

import dev.up2up.demospringbootgis.dto.GetNearbyTambonListRequest;
import dev.up2up.demospringbootgis.model.Tambon;
import dev.up2up.demospringbootgis.service.TambonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tambons")
@RequiredArgsConstructor
public class TambonController {

    private final TambonService tambonService;

    @GetMapping
    public List<Tambon> getAllTambons() {
        return tambonService.findAll();
    }

    @GetMapping("/nearby")
    public List<Object[]> getNearbyTambon(
            @RequestParam double latitude,
            @RequestParam double longitude,
            @RequestParam(defaultValue = "1000.0") double distance
    ) {
        GetNearbyTambonListRequest request = new GetNearbyTambonListRequest(
                latitude,
                longitude,
                distance
        );
        return tambonService.findNearbyTambon(request);
    }

}
