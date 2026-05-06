package cl.matias.citas.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import cl.matias.citas.model.Cita;
import cl.matias.citas.repository.CitaRepository;
import cl.matias.citas.client.PacienteClient;
import cl.matias.citas.dto.PacienteDTO;

@Service
@RequiredArgsConstructor
public class CitaService {

    private final CitaRepository citaRepository;
    private final PacienteClient pacienteClient;

    public Cita crearCita(Cita cita){
        //1. Usamos feign para ir al microservicio de paciente y traer sus datos.
        PacienteDTO paciente = pacienteClient.obtenerPacientePorId(cita.getId());

        if(paciente == null){
            throw new RuntimeException("Paciente no encontrado");
        }

        System.out.println("Creando cita para : " + paciente.getNombre());

        //2. Guardamos la cita en nuestra propia base de datos
        return citaRepository.save(cita);

    }

}
