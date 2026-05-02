package com.klef.fsad.exam.Controller;

import com.klef.fsad.exam.Entity.InvoiceEntity;
import com.klef.fsad.exam.Service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoice")
public class InvoiceController {

    @Autowired
    private InvoiceService service;

    // POST API
    @PostMapping("/add")
    public InvoiceEntity addInvoice(@RequestBody InvoiceEntity invoice) {
        return service.addInvoice(invoice);
    }

    // GET API
    @GetMapping("/all")
    public List<InvoiceEntity> getAllInvoices() {
        return service.getAllInvoices();
    }
}