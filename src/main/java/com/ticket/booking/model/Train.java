package com.ticket.booking.model;

	import jakarta.persistence.*;
	import lombok.*;

	@Entity
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public class Train {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String trainNumber;
	    private String trainName;
	    private String source;
	    private String destination;
	    private int totalSeats;
	}



