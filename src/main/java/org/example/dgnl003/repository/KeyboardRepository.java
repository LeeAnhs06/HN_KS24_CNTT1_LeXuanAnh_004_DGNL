package org.example.dgnl003.repository;

import org.example.dgnl003.entity.KeyboardPart;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface KeyboardRepository extends JpaRepository<KeyboardPart, Long> {
}