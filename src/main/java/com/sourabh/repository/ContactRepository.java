package com.sourabh.repository;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sourabh.entity.Contacts;

@Repository
public interface ContactRepository extends JpaRepository<Contacts, Serializable> {


}
