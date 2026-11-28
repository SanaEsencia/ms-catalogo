package cl.sanaesencia.catalogo.Repository;

import cl.sanaesencia.catalogo.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}