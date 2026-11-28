package cl.sanaesencia.catalogo.Service;

import cl.sanaesencia.catalogo.Repository.ProductoRepository;
import cl.sanaesencia.catalogo.model.Producto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

// Logica de negocio de los productos
@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public Producto obtener(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Producto con id " + id + " no encontrado"));
    }
}