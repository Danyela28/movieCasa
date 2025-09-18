
package com.TGarciaMovieDb.Controller;

import com.TGarciaMovieDb.Service.LoginService;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller 
@RequestMapping("/auth")
public class LoginController {
     private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

     //Generar token 
    @GetMapping("/token")
    public ResponseEntity<String> generarToken() {
        return loginService.generarRequestToken();
    }

    // Login con validación y creación de sesión
    @PostMapping("/login")
    public ResponseEntity<Map> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");
        String requestToken = body.get("request_token"); 

        return loginService.validarTokenConLogin(username, password, requestToken);
    }

    // Verificar sesión
    @GetMapping("/check-session")
    public ResponseEntity<String> checkSession() {
        if (loginService.existeSesion()) {
            return ResponseEntity.ok("Sesión activa");
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("No hay sesión activa");
        }
    }

    // Logout
    @PostMapping("/logout")
    public ResponseEntity<String> logout() {
        loginService.logout();
        return ResponseEntity.ok("Sesión cerrada");
    }



    // acceso a otra vista protegida
    @GetMapping("/moviedb")
    public String accedermoviedb() {
        if (loginService.existeSesion()) {
            return "moviedb";
        } else {
            return "redirect:/auth/login-view"; 
        }
    }

    // Vista de login 
    @GetMapping("/login-view")
    public String LoginV() {
        return "login"; 
    }
}
