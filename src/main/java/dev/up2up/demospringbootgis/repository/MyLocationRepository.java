package dev.up2up.demospringbootgis.repository;

import dev.up2up.demospringbootgis.model.MyLocation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MyLocationRepository extends JpaRepository<MyLocation, Long> {
}
