package cl.sanaesencia.catalogo.Controller;

import cl.sanaesencia.catalogo.Service.PromocionService;
import cl.sanaesencia.catalogo.model.Promocion;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Rutas de las promociones (las administra el centro)
@RestController
@RequestMapping("/api/promociones")
@RequiredArgsConstructor
public class PromocionController {

    private final PromocionService promocionService;

    @GetMapping
    public ResponseEntity<List<Promocion>> listar() {
        return ResponseEntity.ok(promocionService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Promocion> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(promocionService.obtener(id));
    }
}