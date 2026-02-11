package com.daw.onepiece.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.daw.onepiece.dtos.TripulacionDTO;
import com.daw.onepiece.entities.TripulacionEntity;

public interface TripulacionRepository extends JpaRepository<TripulacionEntity, Long> {

	@Query("""
			    SELECT new com.daw.onepiece.dtos.TripulacionDTO(
			        t.id,
			        t.nombre,
			        t.barco,
			        CASE WHEN t.estaActiva = true THEN 1 ELSE 0 END,
			        COUNT(r.id)
			    )
			    FROM TripulacionEntity t
			    LEFT JOIN t.reclutamientos r ON r.esMiembroActual = true
			    WHERE (:nombre IS NULL OR LOWER(t.nombre) LIKE LOWER(CONCAT('%', :nombre, '%')))
			      AND (:barco IS NULL OR LOWER(t.barco) LIKE LOWER(CONCAT('%', :barco, '%')))
			      AND (:soloActivas IS NULL OR t.estaActiva = true)
			    GROUP BY t.id, t.nombre, t.barco, t.estaActiva
			    ORDER BY t.id
			""")
	List<TripulacionDTO> buscarTripulaciones(@Param("nombre") String nombre, @Param("barco") String barco,
			@Param("soloActivas") Boolean soloActivas);

	@Query("""
		      SELECT t FROM TripulacionEntity t
			   WHERE t.estaActiva = true
			   ORDER BY t.nombre
			""")
	List<TripulacionEntity> listarTripulacionesActivas();
}

/*DLM */
