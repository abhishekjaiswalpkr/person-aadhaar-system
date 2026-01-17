package com.example.personaadhaar.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.example.personaadhaar.entity.Aadhaar;

public interface AadhaarRepository extends JpaRepository<Aadhaar, Long> {
}

