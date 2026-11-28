package cl.sanaesencia.catalogo.Service;

import cl.sanaesencia.catalogo.Repository.PromocionRepository;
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
}