package org.writer.bookings.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "seats")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seat {
    @EmbeddedId
    private SeatId id;

    @Column(name = "fare_conditions", nullable = false, length = 10)
    private String fareConditions;

    @MapsId("aircraftCode")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aircraft_code", insertable = false, updatable = false)
    private Aircraft aircraft;

}
