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

    @GetMapping
    public List<ProdutoDTO> listAll() {
        return ProdutoDTO.from(service.listAll());
    }

    @GetMapping("/{id}")
    public ProdutoDTO get(@PathVariable String id) {
        return ProdutoDTO.from(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<ProdutoDTO> create(@Valid @RequestBody ProdutoRequest request) {
        var produto = service.create(request.toProduto(null));
        var uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(produto.id()).toUri();
        return ResponseEntity.created(uri).body(ProdutoDTO.from(produto));
    }

    @PutMapping("/{id}")
    public ProdutoDTO update(@PathVariable String id, @Valid @RequestBody ProdutoRequest request) {
        return ProdutoDTO.from(service.update(request.toProduto(id)));
    }
}
