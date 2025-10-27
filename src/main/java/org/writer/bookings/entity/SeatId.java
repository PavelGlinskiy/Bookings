package org.writer.bookings.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeatId implements Serializable {
    @Column(name = "aircraft_code", length = 3)
    private String aircraftCode;

    @Column(name = "seat_no", length = 4)
    private String seatNo;
}
