package com.vcube.thymleaf.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.thymleaf.model.Contact;

public interface ContactRepository extends JpaRepository<Contact, Integer> {

    List<Contact> findByNameContainingIgnoreCase(String name);

}