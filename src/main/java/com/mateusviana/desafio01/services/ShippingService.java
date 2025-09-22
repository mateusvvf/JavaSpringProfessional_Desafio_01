package com.mateusviana.desafio01.services;

import org.springframework.stereotype.Service;

import com.mateusviana.desafio01.entities.Order;

@Service
public class ShippingService {
	
	public double shipment(Order order) {
		double shipment;
		double basicValue = order.getBasic();
		
		if (basicValue < 100) shipment = 20.0;
		else if (basicValue < 200) shipment = 12.0;
		else shipment = 0.0;
		
		return shipment;
	}

}
