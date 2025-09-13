package com.sourabh.consumer.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
public class ConsumerEntity {

		private Integer id;
		private String name;
		private Long phno;
		private String email;
		
	}

