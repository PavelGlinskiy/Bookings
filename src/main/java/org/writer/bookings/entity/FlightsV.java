package org.writer.bookings.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Subselect;

import java.time.OffsetDateTime;

@Entity
@Immutable
@Subselect("SELECT f.flight_id, f.flight_no, f.scheduled_departure," +
        "f.scheduled_arrival, f.departure_airport, f.arrival_airport," +
        "f.status, f.aircraft_code, f.actual_departure, f.actual_arrival FROM flights f")
@Getter
public class FlightsV {
    @Id
    @Column(name = "flight_id")
    private Integer flightId;

    @Column(name = "flight_no")
    private String flightNo;

    @Column(name = "scheduled_departure")
    private OffsetDateTime scheduledDeparture;
}
