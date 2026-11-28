package cl.sanaesencia.catalogo.Controller;

import cl.sanaesencia.catalogo.Service.TerapeutaService;
import cl.sanaesencia.catalogo.model.Terapeuta;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Rutas de los profesionales (solo lectura)
@RestController
@RequestMapping("/api/terapeutas")
@RequiredArgsConstructor
public class TerapeutaController {

    private final TerapeutaService terapeutaService;

    @GetMapping
    public ResponseEntity<List<Terapeuta>> listar() {
        return ResponseEntity.ok(terapeutaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Terapeuta> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(terapeutaService.obtener(id));
    }
}