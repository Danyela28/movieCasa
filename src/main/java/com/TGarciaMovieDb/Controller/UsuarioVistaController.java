
package com.TGarciaMovieDb.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/usuario")
public class UsuarioVistaController {

    @GetMapping("/vista-favoritos")
    public String favoritosView() {
        return "favoritos"; 
    }
    // Vista de detalles del usuario (usa DetailUsuario.html)
    @GetMapping("/vista-detalles")
    public String detallesView() {
        return "DetailUsuario"; 
    }
}

