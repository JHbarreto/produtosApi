package com.jhbarreto.produtosapi.controller;

import com.jhbarreto.produtosapi.model.Produto;
import com.jhbarreto.produtosapi.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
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
    @GetMapping("/{id}")
    public Produto getId(@PathVariable("id") String id){
        return produtoRepostory.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") String id){
        produtoRepostory.deleteById(id);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable("id") String id,
                       @RequestBody Produto produto){
        produto.setId(id);
        produtoRepostory.save(produto);
    }
    @GetMapping
    public List<Produto> search(@RequestParam("name") String name) {
        return produtoRepostory.findByName(name);
    }
}
