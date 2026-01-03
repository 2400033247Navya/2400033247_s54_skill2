package com.store.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "skill_product")
public class Product {
	@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	private int pid;
	@Column(length = 20,nullable = false)
	private String name;

	
	
	
	


}
 