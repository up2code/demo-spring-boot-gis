package dev.up2up.demospringbootgis.service;

import dev.up2up.demospringbootgis.dto.GetNearbyTambonListRequest;
import dev.up2up.demospringbootgis.model.Tambon;
import dev.up2up.demospringbootgis.repository.TambonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TambonService {

    private final TambonRepository tambonRepository;

    public List<Tambon> findAll() {
        return tambonRepository.findAll();
    }

    public List<Object[]> findNearbyTambon(GetNearbyTambonListRequest request) {
        return tambonRepository
                .findLocationsWithinDistance(
                        request.longitude(),
                        request.latitude(),
                        request.distance()
                );
    }
}
