package cl.sanaesencia.catalogo.Service;

import cl.sanaesencia.catalogo.Repository.ServicioRepository;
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

    public List<Servicio> listar() {
        return servicioRepository.findAll();
    }

    // Si no existe lanza NoSuchElementException (despues se convierte en 404)
    public Servicio obtener(Long id) {
        return servicioRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Servicio con id " + id + " no encontrado"));
    }
}