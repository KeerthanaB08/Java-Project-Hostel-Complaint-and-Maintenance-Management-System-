package com.hostel.complaint.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hostel.complaint.entity.Warden;

@Repository
public interface WardenRepository extends JpaRepository<Warden, Long> {

    Optional<Warden> findByWardenId(String wardenId);

    boolean existsByWardenId(String wardenId);

    List<Warden> findAllByOrderByCreatedAtDesc();
}
