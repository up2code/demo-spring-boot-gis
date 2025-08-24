package dev.up2up.demospringbootgis.dto;

public record CreateMyLocationRequest(
        String name,
        double latitude,
        double longitude
) {

}
