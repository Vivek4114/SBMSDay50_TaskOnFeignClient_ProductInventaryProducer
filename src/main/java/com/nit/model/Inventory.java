package com.nit.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "InventroyTab")
@Entity
 
public class Inventory {

	@Id
	@SequenceGenerator(name ="inven" , sequenceName = "inven_seq", initialValue = 100, allocationSize = 1)
	@GeneratedValue(generator = "inven" ,strategy = GenerationType.SEQUENCE)
	private Long productId;

	 
	private Integer availableQuantity;

 
	@Column(length = 30)
	private String warehouseLocation;

}
