package com.gaurav.certverify.certificate;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface CertificateRepository extends MongoRepository<Certificate, String> {

Optional<Certificate>findByCode(String code);

boolean existsByCode(String code);
List<Certificate> findByEventIdOrderByIssuedAtDesc(String eventId);
long countAllByEventId(String eventId);

}
