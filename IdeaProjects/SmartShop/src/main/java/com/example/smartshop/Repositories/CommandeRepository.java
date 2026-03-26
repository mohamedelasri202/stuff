package com.example.smartshop.Repositories;

import com.example.smartshop.Models.Client;
import com.example.smartshop.Models.Commande;
import com.example.smartshop.Models.Enums.OrderStatus;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.FluentQuery;
import org.springframework.data.repository.query.Param;
import org.yaml.snakeyaml.nodes.CollectionNode;

import java.util.List;
import java.util.function.Function;

public interface CommandeRepository extends JpaRepository<Commande, Long> {
//    Integer id(Long id);
    List<Commande> findAllByClientId(Long clientId);








}
