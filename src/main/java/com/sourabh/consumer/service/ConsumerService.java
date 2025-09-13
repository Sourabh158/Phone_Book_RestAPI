package com.sourabh.consumer.service;

import java.util.List;

import com.sourabh.consumer.entity.ConsumerEntity;
import com.sourabh.entity.Contacts;

public interface ConsumerService {

	public String saveContactDetails(ConsumerEntity contacts);
	
	public List<ConsumerEntity> getAllContacts();
	
	public ConsumerEntity getById(Integer id);
	
	public String deleteById(Integer id);
	
}
