package com.sourabh.service;

import java.awt.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.sourabh.entity.Contacts;

import com.sourabh.repository.ContactRepository;

@Service
public class ContactsServiceImpl implements ContactsService {

	@Autowired
	private ContactRepository contactRepository;
	
	@Override
	public String saveContactDetails(Contacts contact) {
		contactRepository.save(contact);
		return "success";
	}

	@Override
	public java.util.List<Contacts> getAllContacts() {
		return contactRepository.findAll();
	}

	@Override
	public Contacts getById(Integer id) {
	Optional<Contacts>findById = contactRepository.findById(id);
	if(findById.isPresent()) {
		return findById.get();
	}
		return null;
	}

	@Override
	public String deleteById(Integer id) {
		if(contactRepository.existsById(id)) {
			contactRepository.deleteById(id);
			return "Delete Successfully";
		}else {
			return "No Records Found";
	}
	}
	
	
}
	