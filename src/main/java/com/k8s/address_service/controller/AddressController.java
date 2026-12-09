package com.k8s.address_service.controller;

import com.k8s.address_service.dto.AddressRequest;
import com.k8s.address_service.entity.Address;
import com.k8s.address_service.service.AddressService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/addresses")
@Slf4j
public class AddressController {
    private final AddressService service;

    public AddressController(AddressService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Address> create(@Valid @RequestBody AddressRequest r) {
        log.info("Creating address for student {}", r.studentId());
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(r));
    }

    @GetMapping("/{id}")
    public Address get(@PathVariable Long id) {
        log.info("Fetching address {}", id);
        return service.get(id);
    }

    @GetMapping("/student/{studentId}")
    public Address byStudent(@PathVariable Long studentId) {
        log.info("Fetching address for student {}", studentId);
        return service.byStudent(studentId);
    }

    @PutMapping("/{id}")
    public Address update(@PathVariable Long id, @Valid @RequestBody AddressRequest r) {
        log.info("Updating address {}", id);
        return service.update(id, r);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        log.info("Deleting address {}", id);
        service.delete(id);
    }
}
