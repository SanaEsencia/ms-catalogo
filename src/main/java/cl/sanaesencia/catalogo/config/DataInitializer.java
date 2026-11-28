package cl.sanaesencia.catalogo.config;

import cl.sanaesencia.catalogo.Repository.ProductoRepository;
import cl.sanaesencia.catalogo.Repository.PromocionRepository;
import cl.sanaesencia.catalogo.Repository.ServicioRepository;
import cl.sanaesencia.catalogo.Repository.TerapeutaRepository;
import cl.sanaesencia.catalogo.model.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

// Carga el catalogo de prueba (datos ficticios) solo si las tablas estan vacias.
// Son los mismos datos que tenia la app escritos a mano en CatalogoRepository
@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final TerapeutaRepository terapeutaRepository;
    private final ServicioRepository servicioRepository;
    private final ProductoRepository productoRepository;
    private final PromocionRepository promocionRepository;

    @Override
    public void run(String... args) {
        if (terapeutaRepository.count() > 0) {
            log.info("DataInitializer: el catalogo ya tiene datos, se omite la carga inicial");
            return;
        }

        // Primero los profesionales, para que queden con id 1 a 5.
        // El profesional 2 es el de la cuenta terapeuta@sanaesencia.cl
        terapeutaRepository.save(new Terapeuta(null, "Ps. Camila Rojas", "Psicología", "Psicóloga infanto juvenil, trabaja con niños y adolescentes.", Modalidad.AMBAS, false));
        terapeutaRepository.save(new Terapeuta(null, "Ps. Matías Soto", "Psicología", "Psicólogo de adultos y adolescentes con enfoque integrativo.", Modalidad.AMBAS, true));
        terapeutaRepository.save(new Terapeuta(null, "Fga. Valentina Muñoz", "Fonoaudiología", "Fonoaudióloga especialista en lenguaje infantil.", Modalidad.PRESENCIAL, true));
        terapeutaRepository.save(new Terapeuta(null, "T.O. Javiera Pizarro", "Terapia ocupacional", "Terapeuta ocupacional, integración sensorial y autonomía.", Modalidad.PRESENCIAL, true));
        terapeutaRepository.save(new Terapeuta(null, "Ter. Francisca Vera", "Terapias integrativas", "Terapeuta floral y de aromaterapia.", Modalidad.AMBAS, true));

        // Servicios: la ultima lista son los ids de los profesionales que lo atienden
        servicioRepository.save(new Servicio(null, "Psicoterapia infanto juvenil", "Psicología", "Acompañamiento emocional para niños y adolescentes.", 50, 30000, Modalidad.AMBAS, List.of(1L, 2L)));
        servicioRepository.save(new Servicio(null, "Psicoterapia adultos", "Psicología", "Espacio de escucha y herramientas para el día a día.", 50, 30000, Modalidad.AMBAS, List.of(2L)));
        servicioRepository.save(new Servicio(null, "Fonoaudiología", "Fonoaudiología", "Evaluación y terapia de lenguaje y comunicación.", 45, 25000, Modalidad.PRESENCIAL, List.of(3L)));
        servicioRepository.save(new Servicio(null, "Terapia ocupacional", "Terapia ocupacional", "Apoyo para la autonomía en actividades diarias.", 45, 25000, Modalidad.PRESENCIAL, List.of(4L)));
        servicioRepository.save(new Servicio(null, "Terapia floral", "Terapias integrativas", "Esencias florales personalizadas.", 40, 20000, Modalidad.AMBAS, List.of(5L)));

        productoRepository.save(new Producto(null, "Kit Calma", CategoriaProducto.KIT, "Roll-on, bruma y esencia floral para momentos de ansiedad.", 18990, 12));
        productoRepository.save(new Producto(null, "Kit Sueño", CategoriaProducto.KIT, "Bruma para almohada y roll-on de lavanda.", 16990, 8));
        productoRepository.save(new Producto(null, "Roll-on Lavanda", CategoriaProducto.ROLL_ON, "Aceite esencial de lavanda para aplicar en las muñecas.", 6990, 25));
        productoRepository.save(new Producto(null, "Roll-on Cítrico", CategoriaProducto.ROLL_ON, "Mezcla de naranja y limón para empezar el día.", 6990, 0));
        productoRepository.save(new Producto(null, "Bruma Almohada", CategoriaProducto.BRUMA, "Bruma de manzanilla y lavanda para antes de dormir.", 8990, 15));
        productoRepository.save(new Producto(null, "Bruma Eucalipto", CategoriaProducto.BRUMA, "Bruma ambiental de eucalipto para el hogar.", 8490, 10));

        promocionRepository.save(new Promocion(null, "Vuelve a tu terapia", "Descuento para pacientes que llevan tiempo sin agendar.", 20, "Inactivos"));
        promocionRepository.save(new Promocion(null, "Primera sesión", "Descuento en la primera sesión para pacientes nuevos.", 15, "Nuevos"));

        log.info(">>> DataInitializer: {} profesionales, {} servicios, {} productos y {} promociones cargados",
                terapeutaRepository.count(), servicioRepository.count(),
                productoRepository.count(), promocionRepository.count());
    }
}