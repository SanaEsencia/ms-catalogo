package cl.sanaesencia.catalogo.Service;

import cl.sanaesencia.catalogo.Repository.TerapeutaRepository;
import cl.sanaesencia.catalogo.model.Terapeuta;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

// Logica de negocio de los profesionales
@Service
@RequiredArgsConstructor
public class TerapeutaService {

    private final TerapeutaRepository terapeutaRepository;

    public List<Terapeuta> listar() {
        return terapeutaRepository.findAll();
    }

    public Terapeuta obtener(Long id) {
        return terapeutaRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Profesional con id " + id + " no encontrado"));
    }
}