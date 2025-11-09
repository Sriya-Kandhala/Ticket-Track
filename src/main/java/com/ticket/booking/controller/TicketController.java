package com.ticket.booking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ticket.booking.model.Ticket;
import com.ticket.booking.model.Train;
import com.ticket.booking.service.TicketService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
	
	@Autowired
    private TicketService ticketService;

    
    @PostMapping("/book")
    public Ticket bookTicket(@RequestParam Long userId, @RequestParam Long trainId, @RequestParam int seats) throws Exception {
        return ticketService.bookTicket(userId, trainId, seats);
    }

    @GetMapping("/{pnr}")
    public Optional<Ticket> getTicket(@PathVariable String pnr) {
        return ticketService.getTicketByPnr(pnr);
    }
    
    @GetMapping("/search")
    public List<Train> searchTrains(@RequestParam String source, @RequestParam String destination) {
        return ticketService.searchTrains(source, destination);
    }
}

