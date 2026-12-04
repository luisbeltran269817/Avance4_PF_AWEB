package mycompany.Avance4AWEB.repository;

import mycompany.Avance4AWEB.model.VarianteProducto;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VarianteProductoRepository extends JpaRepository<VarianteProducto, Long> {

    //si plataforma o buscar vienen vacios ("") no se filtra por ellos
    @Query("""
            SELECT v FROM VarianteProducto v
            JOIN v.producto p
            WHERE v.activo = true
              AND (:plataforma = '' OR LOWER(v.plataforma) LIKE LOWER(CONCAT('%', :plataforma, '%')))
              AND (:buscar = ''
                   OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', :buscar, '%'))
                   OR LOWER(p.descripcion) LIKE LOWER(CONCAT('%', :buscar, '%')))
            """)
    List<VarianteProducto> filtrarCatalogo(@Param("plataforma") String plataforma,
                                           @Param("buscar") String buscar,
                                           Sort sort);
}