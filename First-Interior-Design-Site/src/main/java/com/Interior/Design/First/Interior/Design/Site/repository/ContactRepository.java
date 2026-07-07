package com.Interior.Design.First.Interior.Design.Site.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Interior.Design.First.Interior.Design.Site.entity.Contact;

public interface ContactRepository
       extends JpaRepository<Contact, Integer> {

}