package com.progresssoft.fx_deals.repository;

import com.progresssoft.fx_deals.model.Deal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DealRepository extends JpaRepository<Deal, String> {
}
