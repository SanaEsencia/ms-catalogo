package cl.sanaesencia.catalogo.Repository;

import cl.sanaesencia.catalogo.model.Promocion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PromocionRepository extends JpaRepository<Promocion, Long> {

    // Spring arma la consulta solo a partir del nombre del metodo
    boolean existsByTituloIgnoreCase(String titulo);

    // Para editar: busca el titulo en las otras promociones (no en la misma)
    boolean existsByTituloIgnoreCaseAndIdNot(String titulo, Long id);
}