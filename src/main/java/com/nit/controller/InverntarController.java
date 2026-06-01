package com.nit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nit.model.Inventory;
import com.nit.service.InverntaryService;

import jakarta.ws.rs.GET;

@RestController
@RequestMapping("/inven")
public class InverntarController {
	
	@Autowired
	private InverntaryService service;
	
	
	@PostMapping("/save")
	public ResponseEntity<Inventory> saveInven(@RequestBody Inventory inven) {
		Inventory saveInven = service.saveInven(inven);
		
		return new ResponseEntity<Inventory>(saveInven, HttpStatus.OK);
		 
	}
	
	
	@PutMapping("/update")
	public ResponseEntity<Inventory> updateInven(@RequestParam Long id,  @RequestBody Inventory inven) {
	 Inventory updateInven = service.updateInven(id, inven);
	 return new ResponseEntity<Inventory>(updateInven, HttpStatus.OK);
		 
		
	}
	
	@GetMapping("/find")
	public ResponseEntity<Inventory> findById(@RequestParam Long id) {
		
		Inventory byId = service.findById(id);
		
		 return new ResponseEntity<Inventory>(byId, HttpStatus.OK);
		 
	}

	@GetMapping("/all")
	public ResponseEntity<List<Inventory>> findAllInven(){
		List<Inventory> allInven = service.findAllInven();
		return new ResponseEntity<List<Inventory>>(allInven, HttpStatus.OK);
	}
	
	@DeleteMapping("/delete")
	public  ResponseEntity<String> deleteById(@RequestParam Long id) {
		 
		String deleteById = service.deleteById(id);
		  return new ResponseEntity<String>(deleteById, HttpStatus.OK);
	}

}
