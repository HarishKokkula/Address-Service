package com.k8s.address_service.service;

import com.k8s.address_service.dto.AddressRequest;
import com.k8s.address_service.entity.Address;
import com.k8s.address_service.repository.AddressRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.NOT_FOUND;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AddressService {
    private final AddressRepository repo;

    public AddressService(AddressRepository repo) {
        this.repo = repo;
    }

    public Address get(Long id) {
        log.debug("Looking up address {}", id);
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Address not found"));
    }

    public Address byStudent(Long id) {
        log.debug("Looking up address for student {}", id);
        return repo.findFirstByStudentId(id).orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Address not found"));
    }

    public Address save(AddressRequest r) {
        log.debug("Persisting address for student {}", r.studentId());
        return repo.save(new Address(r.studentId(), r.city(), r.state(), r.country(), r.pincode()));
    }

    public Address update(Long id, AddressRequest r) {
        log.debug("Persisting changes to address {}", id);
        Address a = get(id);
        a.setStudentId(r.studentId());
        a.setCity(r.city());
        a.setState(r.state());
        a.setCountry(r.country());
        a.setPincode(r.pincode());
        return repo.save(a);
    }

    public void delete(Long id) {
        log.info("Removing address {}", id);
        if (!repo.existsById(id)) throw new ResponseStatusException(NOT_FOUND, "Address not found");
        repo.deleteById(id);
    }
}
