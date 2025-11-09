package com.tnsif.certificateservice.repository;
import com.tnsif.certificateservice.entity.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CertificateRepository extends JpaRepository<Certificate, Long> {
    // You can add custom query methods here later if needed
}