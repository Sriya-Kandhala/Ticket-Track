package com.ticket.booking.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ticket.booking.model.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long>{

	Optional<Ticket> findByPnr(String pnr);

}
