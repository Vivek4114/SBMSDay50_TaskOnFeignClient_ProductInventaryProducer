package com.nit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.model.Inventory;
import com.nit.repository.InventaryRepository;

@Service
public class InverntaryService {

	@Autowired
	InventaryRepository repo;

	public Inventory saveInven(Inventory inven) {
		return repo.save(inven);
	}
	
	
	public Inventory updateInven(Long id, Inventory inven) {
	 
		if(repo.existsById(id)) {
			Inventory inventory = repo.findById(id).get();
			inventory.setAvailableQuantity(inven.getAvailableQuantity());
			inventory.setWarehouseLocation(inven.getWarehouseLocation());
		return	repo.save(inventory);
			
		} else {
			throw new IllegalArgumentException("Id is not found");
		}
		
	}
	
	public Inventory findById(Long id) {
		if(repo.existsById(id))
		return repo.findById(id).get();
		else
			throw new IllegalArgumentException("Id is not found");
	}

	
	public List<Inventory> findAllInven(){
		return repo.findAll();
	}
	
	public String deleteById(Long id) {
		if(repo.existsById(id)) {
			repo.deleteById(id);
			return "record is deleted";
		}
		else
			throw new IllegalArgumentException("Id is not found");

	}
}
