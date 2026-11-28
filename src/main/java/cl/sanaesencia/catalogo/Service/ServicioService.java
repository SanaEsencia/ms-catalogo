package cl.sanaesencia.catalogo.Service;

import cl.sanaesencia.catalogo.Repository.ServicioRepository;
import cl.sanaesencia.catalogo.Repository.TerapeutaRepository;
import cl.sanaesencia.catalogo.exception.DatosInvalidosException;
import cl.sanaesencia.catalogo.model.Servicio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

// Logica de negocio de los servicios del catalogo
@Service
@RequiredArgsConstructor
public class ServicioService {

    private final ServicioRepository servicioRepository;
    private final TerapeutaRepository terapeutaRepository;

    public List<Servicio> listar() {
        return servicioRepository.findAll();
    }

    // Si no existe lanza NoSuchElementException (responde 404)
    public Servicio obtener(Long id) {
        return servicioRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Servicio con id " + id + " no encontrado"));
    }

    public Servicio crear(Servicio servicio) {
        validarProfesionales(servicio.getTerapeutaIds());
        servicio.setId(null); // el id lo pone MySQL
        return servicioRepository.save(servicio);
    }

    public Servicio actualizar(Long id, Servicio datos) {
        obtener(id); // si no existe, 404
        validarProfesionales(datos.getTerapeutaIds());
        datos.setId(id);
        return servicioRepository.save(datos);
    }

    public void eliminar(Long id) {
        obtener(id);
        servicioRepository.deleteById(id);
    }

    // Regla: al menos un profesional y todos deben existir
    private void validarProfesionales(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new DatosInvalidosException("Debe indicar al menos un profesional");
        }
        for (Long terapeutaId : ids) {
            if (!terapeutaRepository.existsById(terapeutaId)) {
                throw new DatosInvalidosException("El profesional con id " + terapeutaId + " no existe");
            }
        }
    }
}