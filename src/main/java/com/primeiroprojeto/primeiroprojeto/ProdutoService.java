package com.primeiroprojeto.primeiroprojeto;

import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProdutoService {

    private final  ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository){
        this.produtoRepository = produtoRepository;
    }

    public List listarTodos(){
        return produtoRepository.findAll();
    }

    public Produto salvar(Produto produto) {

        return produtoRepository.save(produto);
    }

    public void deletar(Long id){
        produtoRepository.deleteAllById(id);
    }

}
