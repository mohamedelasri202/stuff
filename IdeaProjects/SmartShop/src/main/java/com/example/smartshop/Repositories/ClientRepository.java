package com.example.smartshop.Repositories;

import com.example.smartshop.Models.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.nio.file.LinkOption;
import java.util.List;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

 List<Client>finAll();
 




}
