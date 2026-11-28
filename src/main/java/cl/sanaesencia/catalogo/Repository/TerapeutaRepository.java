package cl.sanaesencia.catalogo.Repository;

import cl.sanaesencia.catalogo.model.Terapeuta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TerapeutaRepository extends JpaRepository<Terapeuta, Long> {
}