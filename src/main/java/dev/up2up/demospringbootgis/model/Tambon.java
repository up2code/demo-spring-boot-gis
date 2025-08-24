package dev.up2up.demospringbootgis.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import org.locationtech.jts.geom.Point;

@Data
@Entity
@Table(name = "tambon")
public class Tambon {

    @Id
    @Column(name = "TA_ID")
    private Integer taId;

    @Column(name = "AD_LEVEL")
    private Integer adLevel;

    @Column(name = "TAMBON_T", length = 50)
    private String tambonThai;

    @Column(name = "TAMBON_E", length = 50)
    private String tambonEnglish;

    @Column(name = "AM_ID")
    private Integer amId;

    @Column(name = "AMPHOE_T", length = 50)
    private String amphoeThai;

    @Column(name = "AMPHOE_E", length = 50)
    private String amphoeEnglish;

    @Column(name = "CH_ID")
    private Integer chId;

    @Column(name = "CHANGWAT_T", length = 50)
    private String changwatThai;

    @Column(name = "CHANGWAT_E", length = 50)
    private String changwatEnglish;

    @Column(name = "LAT")
    private Double latitude;

    @Column(name = "LONG")
    private Double longitude;

}
