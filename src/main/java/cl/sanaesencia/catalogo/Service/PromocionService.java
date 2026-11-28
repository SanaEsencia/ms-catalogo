package cl.sanaesencia.catalogo.Service;

import cl.sanaesencia.catalogo.Repository.PromocionRepository;
import cl.sanaesencia.catalogo.exception.ConflictoException;
import cl.sanaesencia.catalogo.model.Promocion;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

// Logica de negocio de las promociones
@Service
@RequiredArgsConstructor
public class PromocionService {

    private final PromocionRepository promocionRepository;

    public List<Promocion> listar() {
        return promocionRepository.findAll();
    }

    public Promocion obtener(Long id) {
        return promocionRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Promocion con id " + id + " no encontrada"));
    }

    // Regla: no puede haber dos promociones con el mismo titulo (409)
    public Promocion crear(Promocion promocion) {
        if (promocionRepository.existsByTituloIgnoreCase(promocion.getTitulo().trim())) {
            throw new ConflictoException("Ya existe una promocion con ese titulo");
        }
        promocion.setId(null);
        return promocionRepository.save(promocion);
    }

    public Promocion actualizar(Long id, Promocion datos) {
        obtener(id);
        if (promocionRepository.existsByTituloIgnoreCaseAndIdNot(datos.getTitulo().trim(), id)) {
            throw new ConflictoException("Ya existe otra promocion con ese titulo");
        }
        datos.setId(id);
        return promocionRepository.save(datos);
    }

    public void eliminar(Long id) {
        obtener(id);
        promocionRepository.deleteById(id);
    }
}