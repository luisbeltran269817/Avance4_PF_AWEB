package mycompany.Avance4AWEB.controller;

import mycompany.Avance4AWEB.dto.CatalogoItemDTO;
import mycompany.Avance4AWEB.dto.ProductoDTO;
import mycompany.Avance4AWEB.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductosController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public List<ProductoDTO> listar(){
        return productoService.listarProductos();
    }

    @GetMapping("/{id}")
    public ProductoDTO obtenerVariantePorId(@PathVariable Long id){
        return productoService.buscarVariantePorId(id);
    }

    @GetMapping("/catalogo")
    public List<CatalogoItemDTO> catalogo(@RequestParam(required = false) String plataforma,
                                          @RequestParam(required = false) String buscar,
                                          @RequestParam(required = false) String orden){
        return productoService.filtrarCatalogo(plataforma, buscar, orden);
    }
}
