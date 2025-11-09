package com.ticket.booking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ticket.booking.model.Train;

public interface TrainRepository extends JpaRepository<Train, Long>{

	List<Train> findBySourceAndDestination(String source, String destination);

}
