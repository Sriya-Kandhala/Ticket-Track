package com.ticket.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ticket.booking.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
