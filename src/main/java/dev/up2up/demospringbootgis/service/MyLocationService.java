package dev.up2up.demospringbootgis.service;

import dev.up2up.demospringbootgis.dto.CreateMyLocationRequest;
import dev.up2up.demospringbootgis.model.MyLocation;
import dev.up2up.demospringbootgis.repository.MyLocationRepository;
import lombok.RequiredArgsConstructor;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MyLocationService {

    private static final GeometryFactory geometryFactory = new GeometryFactory();

    private final MyLocationRepository myLocationRepository;

    public List<MyLocation> findAll() {
        return myLocationRepository.findAll();
    }

    public MyLocation create(CreateMyLocationRequest request) {
        MyLocation myLocation = new MyLocation();
        myLocation.setName(request.name());
        myLocation.setLatitude(request.latitude());
        myLocation.setLongitude(request.longitude());

        Coordinate coordinate = new Coordinate(request.longitude(), request.latitude());
        Point point = geometryFactory.createPoint(coordinate);
        myLocation.setCoordinate(point);

        return myLocationRepository.save(myLocation);
    }

    public void delete(Long id) {
        myLocationRepository.deleteById(id);
    }

}
