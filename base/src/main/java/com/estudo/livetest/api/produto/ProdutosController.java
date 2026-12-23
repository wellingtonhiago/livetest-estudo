package com.estudo.livetest.api.produto;

import com.estudo.livetest.domain.produto.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutosController {

    private final ProdutoService service;

    public ProdutosController(ProdutoService service) {
        this.service = service;
    }

    // TODO Etapa 3: escreva os 4 endpoints: GET /produtos, GET /produtos/{id}, POST /produtos (201 +
    //    Location), PUT /produtos/{id}. Use ClientesController como modelo
}
