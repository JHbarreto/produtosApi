package com.jhbarreto.produtosapi.controller;

import com.jhbarreto.produtosapi.model.Produto;
import com.jhbarreto.produtosapi.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private ProdutoRepository produtoRepostory;

    public ProdutoController(ProdutoRepository produtoRepostory) {
        this.produtoRepostory = produtoRepostory;
    }

    @PostMapping
    public Produto save(@RequestBody Produto produto){
        System.out.println("Produto recebido:" + produto);

        var id = UUID.randomUUID().toString();
        produto.setId(id);

        produtoRepostory.save(produto);
        return produto;
    }
}
