package com.dev.cmgeotech.repository;

import com.dev.cmgeotech.entity.Todo;
import com.dev.cmgeotech.entity.Status; // if you mapped status as an enum
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    // by owner
    List<Todo> findByOwner_Id(Long userId);

    // by status (comment out if you didn’t add the Status enum field)
    List<Todo> findByStatus(Status status);

    // due soon
    List<Todo> findByDueDateBefore(LocalDate date);
}
