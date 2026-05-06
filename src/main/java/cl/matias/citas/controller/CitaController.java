package cl.matias.citas.controller;

import cl.matias.citas.model.Cita;
import cl.matias.citas.service.CitaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/citas")
@RequiredArgsConstructor
public class CitaController {

    private final CitaService citaService;    

    //endpoint para crear una nueva cita
    @PostMapping
    public ResponseEntity<Cita> crearCita(@RequestBody Cita cita){
        //1. Llamamos al servicio (que a su vez usará feign para verificar el paciente)
        Cita nuevaCita = citaService.crearCita(cita);

        //2.Devolvemos la cita creada con un codigo HTTP 201 created
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaCita);
    }    

}
