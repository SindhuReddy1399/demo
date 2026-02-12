package com.saemushi.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.saemushi.demo.entity.Theater;

@Repository
public interface TheaterRepository extends JpaRepository<Theater, Long> {
}
