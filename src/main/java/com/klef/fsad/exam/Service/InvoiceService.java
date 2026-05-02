package com.klef.fsad.exam.Service;

import com.klef.fsad.exam.Entity.InvoiceEntity;
import com.klef.fsad.exam.Repository.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepository repository;

    // Add Invoice
    public InvoiceEntity addInvoice(InvoiceEntity invoice) {
        return repository.save(invoice);
    }

    // Get All Invoices
    public List<InvoiceEntity> getAllInvoices() {
        return repository.findAll();
    }
}