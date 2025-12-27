package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.examly.springapp.model.MembershipType;
import com.examly.springapp.repository.MembershipTypeRepository;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/membership-types")
public class MembershipTypeController {
    
    @Autowired
    private MembershipTypeRepository membershipTypeRepository;
    
    @RequestMapping("/{id}")
    public String getMembershipType(@PathVariable Long id) {
        return "membershipType";
    }
    
    @PostMapping
    public ResponseEntity<MembershipType> createMembershipType(@RequestBody MembershipType membershipType) {
        MembershipType saved = membershipTypeRepository.save(membershipType);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MembershipType> updateMembershipType(@PathVariable Long id, @RequestBody MembershipType membershipType) {
        membershipType.setTypeId(id);
        MembershipType updated = membershipTypeRepository.save(membershipType);
        return ResponseEntity.ok(updated);
    }
    
    @GetMapping
    public List<MembershipType> getAllMembershipTypes() {
        return membershipTypeRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MembershipType> getMembershipTypeById(@PathVariable Long id) {
        Optional<MembershipType> membershipType = membershipTypeRepository.findById(id);
        return membershipType.map(m -> ResponseEntity.ok(m)).orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<?> getMembershipTypesByName(@PathVariable String name) {
        List<MembershipType> types = membershipTypeRepository.findByTypeName(name);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/price")
    public List<MembershipType> getMembershipTypesByPriceRange(@RequestParam Double min, @RequestParam Double max) {
        return membershipTypeRepository.findByPriceRange(min, max);
    }
    
    @GetMapping("/duration-greater/{duration}")
    public ResponseEntity<?> getMembershipTypesByDurationGreaterThan(@PathVariable Integer duration) {
        List<MembershipType> types = membershipTypeRepository.findByDurationGreaterThan(duration);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found with duration greater than " + duration);
        }
        return ResponseEntity.ok(types);
    }
    
    @GetMapping("/price-less/{price}")
    public ResponseEntity<?> getMembershipTypesByPriceLessThan(@PathVariable Double price) {
        List<MembershipType> types = membershipTypeRepository.findByPriceLessThan(price);
        if (types.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No membership types found");
        }
        return ResponseEntity.ok(types);
    }
}