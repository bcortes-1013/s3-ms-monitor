package com.duoc.ms_monitor.service;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.duoc.ms_monitor.entity.RegistroBus;
import com.duoc.ms_monitor.repository.RegistroBusRepository;
import com.duoc.ms_monitor.dto.UbicacionDTO;

@Service
public class MonitorService {

  @Autowired
  private RegistroBusRepository repository;

  @KafkaListener(
      topics = "ubicaciones_vehiculos", 
      groupId = "grupo-monitor",
      properties = {
          "spring.json.value.default.type=com.duoc.ms_monitor.dto.UbicacionDTO",
          "spring.json.use.type.headers=false",
          "spring.json.trusted.packages=*"
      }
  )
  public void guardarEnOracle(UbicacionDTO dto) {
    RegistroBus nuevoRegistro = new RegistroBus();
    
    // Mapeo 1 a 1 desde el DTO que viene de Kafka
    nuevoRegistro.setIdBus(dto.getIdBus());
    nuevoRegistro.setPatente(dto.getPatente());
    nuevoRegistro.setLatitud(dto.getLatitud());
    nuevoRegistro.setLongitud(dto.getLongitud());
    
    // Usamos la hora actual de la base de datos para el registro
    nuevoRegistro.setFechaRegistro(LocalDateTime.now());

    repository.save(nuevoRegistro);
    System.out.println("!!! [MS_MONITOR] Registro persistido: " + dto.getIdBus() + " en coordenadas: " + dto.getLatitud() + "," + dto.getLongitud());
  }

  @KafkaListener(topics = "horarios", groupId = "grupo-monitor-horarios")
  public void guardarHorario(String mensajeHorario) {
    // Aquí podrías guardar el log del texto que envía el procesador
    System.out.println(">>> [MS_MONITOR] Recibido mensaje de horario para log: " + mensajeHorario);
  }
}