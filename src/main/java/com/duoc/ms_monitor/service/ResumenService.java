package com.duoc.ms_monitor.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.duoc.ms_monitor.entity.ResumenDiario;
import com.duoc.ms_monitor.repository.RegistroBusRepository;
import com.duoc.ms_monitor.repository.ResumenRepository;

@Service
public class ResumenService {

  @Autowired
  private RegistroBusRepository repository; // Este es el que cuenta (la tabla principal)

  @Autowired
  private ResumenRepository resumenRepository; // Necesitarás crear esta interfaz igual a la otra

  // Se ejecuta cada 2 minutos para demostrar el flujo en el video
  @Scheduled(cron = "0 */2 * * * *")
  public void generarResumenEjecutivo() {
      // 1. Contamos cuántos registros hay en la tabla principal
      long total = repository.count();
      
      // 2. Creamos el objeto de resumen
      ResumenDiario resumen = new ResumenDiario();
      resumen.setFechaResumen(LocalDateTime.now());
      resumen.setTotalRegistrosProcesados(total);
      resumen.setEstadoSistema("OPERACIONAL - SINCRONIZADO CON KAFKA");
      
      // 3. Persistimos en Oracle Cloud
      resumenRepository.save(resumen);
      
      System.out.println("!!! [CRON RESUMEN] Se ha generado un nuevo resumen en Oracle. Total: " + total);
  }
  }
