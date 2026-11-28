package cl.sanaesencia.catalogo.Controller;

import cl.sanaesencia.catalogo.Service.ServicioService;
import cl.sanaesencia.catalogo.model.Servicio;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Rutas de los servicios que consume la app (puerto 8083)
@RestController
@RequestMapping("/api/servicios")
@RequiredArgsConstructor
public class ServicioController {

    private final ServicioService servicioService;

    // GET /api/servicios -> lista de servicios
    @GetMapping
    public ResponseEntity<List<Servicio>> listar() {
        return ResponseEntity.ok(servicioService.listar());
    }

    // GET /api/servicios/{id} -> un servicio
    @GetMapping("/{id}")
    public ResponseEntity<Servicio> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(servicioService.obtener(id));
    }
}