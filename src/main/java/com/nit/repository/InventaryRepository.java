package com.nit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nit.model.Inventory;

@Repository
public interface InventaryRepository extends JpaRepository<Inventory, Long>  {

}
