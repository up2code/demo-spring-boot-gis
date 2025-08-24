package dev.up2up.demospringbootgis.repository;

import dev.up2up.demospringbootgis.model.Tambon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TambonRepository extends JpaRepository<Tambon, Long> {

    @Query(value = "SELECT " +
            "tambon_t, amphoe_t, changwat_t, lat, `long`, " +
            "ST_Distance_Sphere(coordinate, ST_PointFromText(CONCAT('POINT(', :targetLat, ' ', :targetLon, ')'), 4326)) AS distance_meters " +
            "FROM tambon " +
            "WHERE ST_Distance_Sphere(coordinate, ST_PointFromText(CONCAT('POINT(', :targetLat, ' ', :targetLon, ')'), 4326)) < :distance " +
            "ORDER BY distance_meters",
            nativeQuery = true)
    List<Object[]> findLocationsWithinDistance(
            @Param("targetLon") double targetLon,
            @Param("targetLat") double targetLat,
            @Param("distance") double distance
    );
}