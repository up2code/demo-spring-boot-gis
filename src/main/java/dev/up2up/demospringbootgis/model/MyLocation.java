package dev.up2up.demospringbootgis.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import org.locationtech.jts.geom.Point;

@Data
@Entity
@Table(name = "my_locations")
public class MyLocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private double latitude;

    private double longitude;

    @JsonIgnore
    @Column(name = "coordinate", nullable = false, columnDefinition = "POINT")
    private Point coordinate;
}
