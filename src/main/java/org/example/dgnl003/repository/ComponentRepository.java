package org.example.dgnl003.repository;

import org.example.dgnl003.entity.ComponentCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComponentRepository extends JpaRepository<ComponentCategory, Long> {
}
