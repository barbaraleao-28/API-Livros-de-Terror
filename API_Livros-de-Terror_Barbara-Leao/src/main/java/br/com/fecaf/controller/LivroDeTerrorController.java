package br.com.fecaf.controller;

import br.com.fecaf.model.LivroDeTerror;
import jakarta.annotation.PostConstruct;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/livroDeTerror")
@CrossOrigin(origins = "*", allowedHeaders = "*")

public class LivroDeTerrorController {
    private List<LivroDeTerror> livrosDeTerror = new ArrayList<>();

    @PostConstruct
    public void carregarJson() {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            InputStream inputStream = getClass()
                    .getResourceAsStream("/data/livros.json");

            livrosDeTerror= objectMapper.readValue(inputStream, new TypeReference<List<LivroDeTerror>>() {});
            System.out.println("✅ JSON de livros de terror carregado com sucesso: " + livrosDeTerror.size() + " livros.");
        } catch (Exception e) {
            System.err.println("❌ Erro ao carregar o JSON de livros: " + e.getMessage());
        }
    }

    @GetMapping
    public List<LivroDeTerror> getLivrosDeTerror() {
        return livrosDeTerror;
    }

    @GetMapping ("/{id}")
    public ResponseEntity<LivroDeTerror> buscarPorId (@PathVariable Long id){
        Optional<LivroDeTerror> encontrado = livrosDeTerror.stream()
                .filter(l -> id.equals (l.getId()))
                .findFirst();
        return encontrado.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());

    }


}
