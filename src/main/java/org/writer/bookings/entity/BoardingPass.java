package org.writer.bookings.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "boarding_passes",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"flight_id", "boarding_no"}),
                @UniqueConstraint(columnNames = {"flight_id", "seat_no"})
        })
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BoardingPass {
    @EmbeddedId
    private BoardingPassId id;

    @Column(name = "boarding_no", nullable = false)
    private Integer boardingNo;

    @Column(name = "seat_no", length = 4, nullable = false)
    private String seatNo;

    @MapsId("flightId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flight_id", insertable = false, updatable = false)
    private Flight flight;

    @MapsId("ticketNo")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_no", insertable = false, updatable = false)
    private Ticket ticket;
}
