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
public class BoardingPassId implements Serializable {
    @Column(name = "ticket_no", length = 13)
    private String ticketNo;

    @Column(name = "flight_id")
    private Integer flightId;
}
