package com.duoc.ms_monitor.repository;

import com.duoc.ms_monitor.entity.RegistroBus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistroBusRepository extends JpaRepository<RegistroBus, Long> {
}