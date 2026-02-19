package com.example.demo.service;

import com.example.demo.model.ContactRequest;
import com.example.demo.model.Lead;
import com.example.demo.repository.LeadRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeadService {

    private final LeadRepository repository;

    public LeadService(LeadRepository repository) {
        this.repository = repository;
    }

    public Lead save(ContactRequest request) {

        Lead lead = new Lead();
        lead.setCompanyName("Unknown Company");
        lead.setContactPerson(request.getName());
        lead.setEmail(request.getEmail());
        lead.setPhone("Not Provided");

        return repository.save(lead);
    }

    public List<Lead> findAll() {
        return repository.findAll();
    }
}