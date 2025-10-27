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

import java.math.BigDecimal;

@Entity
@Table(name = "ticket_flights")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketFlight {
    @EmbeddedId
    private TicketFlightId id;

    @Column(name = "fare_conditions", length = 10, nullable = false)
    private String fareConditions;

    @Column(name = "amount", precision = 10, scale = 2, nullable = false)
    private BigDecimal amount;

    @MapsId("flightId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "flight_id", insertable = false, updatable = false)
    private Flight flight;

    @MapsId("ticketNo")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_no", insertable = false, updatable = false)
    private Ticket ticket;
}
