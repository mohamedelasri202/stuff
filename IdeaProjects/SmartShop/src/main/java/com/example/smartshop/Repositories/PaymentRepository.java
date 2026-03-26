package com.example.smartshop.Repositories;

import com.example.smartshop.Models.Payment;
import com.example.smartshop.Models.Commande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {


    Integer countByCommandeId(Long commandeId);


}