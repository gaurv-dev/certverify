package com.gaurav.certverify.organizer;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface OrganizerRepository extends MongoRepository<Organizer, String> {

    Optional<Organizer> findByEmail(String email);

    boolean existsByEmail(String email);
}