
package com.TGarciaMovieDb.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/movies")
public class MovieController {
    
    private final String apiKey="a3b897398dcd8a40fa323609ad38f3d1";
    private final RestTemplate restTemplate = new RestTemplate();
    
    @GetMapping("/popular")
    public ResponseEntity<?> getPopularMovies(){
        String url = "https://api.themoviedb.org/3/movie/popular?api_key=" + apiKey + "&language=es-ES&page=1";
        return restTemplate.getForEntity(url, String.class);
        
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getMovieDetail(@PathVariable String id){
        String url = "https://api.themoviedb.org/3/movie/" + id + "?api_key=" + apiKey + "&language=es-ES";
        return restTemplate.getForEntity(url, String.class);
    }
    
    
}
