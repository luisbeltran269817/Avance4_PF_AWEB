package mycompany.Avance4AWEB.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CatalogoItemDTO {
    private Long varianteId;
    private String nombre;
    private String descripcion;
    private String plataforma;
    private String imagenUrl;
    private BigDecimal precio;
    private int stock;
}