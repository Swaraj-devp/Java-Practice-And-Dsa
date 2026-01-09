package com.nt.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequestDTO {
	private String name;
	private String description;
	private double price;
	private int quantity;
}
