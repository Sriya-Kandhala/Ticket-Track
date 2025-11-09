package com.ticket.booking.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ticket.booking.exception.InsufficientSeatsException;
import com.ticket.booking.exception.TrainNotFoundException;
import com.ticket.booking.exception.UserNotFoundException;
import com.ticket.booking.model.Ticket;
import com.ticket.booking.model.Train;
import com.ticket.booking.model.User;
import com.ticket.booking.repository.TicketRepository;
import com.ticket.booking.repository.TrainRepository;
import com.ticket.booking.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TicketService {
@Autowired
private TicketRepository ticketRepo;
@Autowired
private  TrainRepository trainRepo;
@Autowired
private UserRepository userRepo;
    
//     Books a ticket for a user on a specific train.
     
    @Transactional
    public Ticket bookTicket(Long userId, Long trainId, int seats) {
        if (seats <= 0) throw new IllegalArgumentException("Seats must be greater than zero");

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
        Train train = trainRepo.findById(trainId)
                .orElseThrow(() -> new TrainNotFoundException("Train not found with id: " + trainId));

        if (train.getTotalSeats() < seats) {
            throw new InsufficientSeatsException("Not enough seats available. Requested: " + seats + ", Available: " + train.getTotalSeats());
        }

        // Deduct seats
        train.setTotalSeats(train.getTotalSeats() - seats);
        trainRepo.save(train);

        // Create and save ticket
        Ticket ticket = new Ticket();
        ticket.setPnr(UUID.randomUUID().toString());
        ticket.setUser(user);
        ticket.setTrain(train);
        ticket.setSeatsBooked(seats);

        return ticketRepo.save(ticket);
    }
  
	public Optional<Ticket> getTicketByPnr(String pnr) {
		return ticketRepo.findByPnr(pnr);
	}
	
	
	public List<Train> searchTrains(String source, String destination) {
        List<Train> trains = trainRepo.findBySourceAndDestination(source, destination);
        if (trains.isEmpty()) {
            throw new RuntimeException("No trains found from " + source + " to " + destination);
        }
        return trains;
    }
}
