package cl.sanaesencia.catalogo.Repository;

import cl.sanaesencia.catalogo.model.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository ya trae findAll, findById, save, deleteById y count
public interface ServicioRepository extends JpaRepository<Servicio, Long> {
}