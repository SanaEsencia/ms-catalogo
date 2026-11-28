package cl.sanaesencia.catalogo.Controller;

import cl.sanaesencia.catalogo.Service.PromocionService;
import cl.sanaesencia.catalogo.model.Promocion;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Rutas de las promociones (las administra el centro desde la app)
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

    // 201 creada, 400 datos invalidos o 409 titulo repetido
    @PostMapping
    public ResponseEntity<Promocion> crear(@Valid @RequestBody Promocion promocion) {
        return ResponseEntity.status(HttpStatus.CREATED).body(promocionService.crear(promocion));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Promocion> actualizar(@PathVariable Long id, @Valid @RequestBody Promocion promocion) {
        return ResponseEntity.ok(promocionService.actualizar(id, promocion));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        promocionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}