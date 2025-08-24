package dev.up2up.demospringbootgis.dto;

public record GetNearbyTambonListRequest (
        double latitude,
        double longitude,
        double distance
) {
}
