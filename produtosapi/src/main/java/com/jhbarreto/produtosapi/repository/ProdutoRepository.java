package com.jhbarreto.produtosapi.repository;

import com.jhbarreto.produtosapi.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository <Produto, String> {
}
