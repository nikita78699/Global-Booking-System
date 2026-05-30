package com.globalbooking.repositories;

import com.globalbooking.entities.ParentUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParentRepository extends JpaRepository<ParentUser, Long> {
}
