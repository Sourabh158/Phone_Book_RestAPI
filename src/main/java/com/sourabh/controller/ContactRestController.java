package com.sourabh.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
import com.sourabh.entity.Contacts;
import com.sourabh.service.ContactsService;

@RestController
public class ContactRestController {
	
	@Autowired
	private ContactsService service;

	@PostMapping(value = "/contact", consumes = "application/json", produces = "application/json")
	public ResponseEntity<String> getPhoneNoDetails(@RequestBody  Contacts contacts) {
	String status = service.saveContactDetails(contacts);
		return new ResponseEntity<>(status,HttpStatus.CREATED);
	}
	
	@GetMapping("/contact/{id}")
	public ResponseEntity<Contacts>getContactById(@PathVariable  Integer id){
		Contacts contact = service.getById(id);
		return new ResponseEntity<>(contact,HttpStatus.OK);
	}
	
	@GetMapping("/contacts")
	public ResponseEntity<List<Contacts>>getAllContacts(){
		List<Contacts> allContacts = service.getAllContacts();
		return new ResponseEntity<>(allContacts,HttpStatus.OK);
	}
	
	@PutMapping(value = "/contact", consumes = "application/json",produces = "application/json")
	public ResponseEntity<String>updatePhoneNoDetails(@RequestBody  Contacts contacts) {
		String status = service.saveContactDetails(contacts);
		return new ResponseEntity<>(status,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/contact/{id}")
	public ResponseEntity<String>deleteContactById(@PathVariable  Integer id){
		String status = service.deleteById(id);
		return new ResponseEntity<>(status,HttpStatus.OK);
	}
	
}
