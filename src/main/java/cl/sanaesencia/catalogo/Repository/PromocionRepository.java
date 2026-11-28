package cl.sanaesencia.catalogo.Repository;

import cl.sanaesencia.catalogo.model.Promocion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PromocionRepository extends JpaRepository<Promocion, Long> {
}