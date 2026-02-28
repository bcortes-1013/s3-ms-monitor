package com.duoc.ms_monitor.repository;

import com.duoc.ms_monitor.entity.ResumenDiario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResumenRepository extends JpaRepository<ResumenDiario, Long> {
}