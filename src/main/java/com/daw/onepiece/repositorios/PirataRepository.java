package com.daw.onepiece.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.daw.onepiece.dtos.PirataDTO;
import com.daw.onepiece.entities.PirataEntity;

public interface PirataRepository extends JpaRepository<PirataEntity, Integer> {

	@Query("""
			    SELECT new com.daw.onepiece.dtos.PirataDTO(
			        p.id,
			        p.nombre,
			        p.frutaDelDiablo,
			        p.fechaNacimiento,
			        i.nombre,
			        i.id,
			        CASE WHEN p.estaActivo = true THEN 1 ELSE 0 END,
			        t.nombre
			    )
			    FROM PirataEntity p
			    LEFT JOIN p.isla i
			    LEFT JOIN p.reclutamientos r ON r.esMiembroActual = true
			    LEFT JOIN r.tripulacion t
			    WHERE (:id IS NULL OR p.id = :id)
			      AND (:nombre IS NULL OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombre, '%')))
			      AND (:fruta IS NULL OR LOWER(p.frutaDelDiablo) LIKE LOWER(CONCAT('%', :fruta, '%')))
			      AND (:soloActivos IS NULL OR p.estaActivo = true)
			    ORDER BY p.id
			""")
	List<PirataDTO> buscarPiratasConFiltrosYTripulacion(@Param("id") Integer id, @Param("nombre") String nombre,
			@Param("fruta") String fruta, @Param("soloActivos") Boolean soloActivos);

	@Query("""
			    SELECT p FROM PirataEntity p
			    WHERE p.estaActivo = true
			    ORDER BY p.nombre
			""")
	List<PirataEntity> listarPiratasActivos();
}
/*DLM */
