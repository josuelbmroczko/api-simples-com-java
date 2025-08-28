package com.primeiroprojeto.primeiroprojeto;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService produtoService;


    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping
    public List listarTodos(){
        return produtoService.listarTodos();
    }


    @PostMapping
    public Produto criar(@RequestBody Produto novoProduto){
        return produtoService.salvar(novoProduto);
    }

}
