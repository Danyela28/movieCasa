package com.TGarciaMovieDb.Controller;

import com.TGarciaMovieDb.Service.LoginService;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    private final String apiKey = "a3b897398dcd8a40fa323609ad38f3d1";
    private final RestTemplate restTemplate = new RestTemplate();
    private final LoginService loginService;

    public UsuarioController(LoginService loginService) {
        this.loginService = loginService;
    }

    private String getSessionId() {
        return loginService.getCurrentSessionId();
    }

    private String getAccountId() {
        String sessionId = getSessionId();
        String accountUrl = "https://api.themoviedb.org/3/account?api_key=" + apiKey + "&session_id=" + sessionId;
        ResponseEntity<Map> accountResp = restTemplate.getForEntity(accountUrl, Map.class);
        return String.valueOf(accountResp.getBody().get("id"));
    }

    @GetMapping("/favoritos")
    public ResponseEntity<?> getFavoritos() {
        String sessionId = getSessionId();
        String accountId = getAccountId();
        String url = "https://api.themoviedb.org/3/account/" + accountId +
                "/favorite/movies?api_key=" + apiKey + "&session_id=" + sessionId + "&language=es-ES&page=1";
        return restTemplate.getForEntity(url, String.class);
    }

    @PostMapping("/favoritos")
    public ResponseEntity<?> toggleFavorito(@RequestParam int movieId, @RequestParam boolean favorite) {
        String sessionId = getSessionId();
        String accountId = getAccountId();
        String url = "https://api.themoviedb.org/3/account/" + accountId + "/favorite?api_key=" + apiKey + "&session_id=" + sessionId;

        Map<String, Object> body = new HashMap<>();
        body.put("media_type", "movie");
        body.put("media_id", movieId);
        body.put("favorite", favorite);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        return restTemplate.postForEntity(url, entity, String.class);
    }

    @GetMapping("/detalles")
    public ResponseEntity<?> getDetallesUsuario() {
        String sessionId = getSessionId();
        String url = "https://api.themoviedb.org/3/account?api_key=" + apiKey + "&session_id=" + sessionId;
        return restTemplate.getForEntity(url, String.class);
    }
}

