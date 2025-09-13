package com.sourabh.service;

import java.util.List;

import com.sourabh.entity.Contacts;

public interface ContactsService {

	public String saveContactDetails(Contacts contact);
	
	public List<Contacts> getAllContacts();
	
	public Contacts getById(Integer id);
	
	public String deleteById(Integer id);
	
}
