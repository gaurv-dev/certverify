package com.gaurav.certverify.event;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface EventRepository extends MongoRepository<Event, String> {
   List<Event> findByOrganizerId(String organizerId);
   Optional<Event> findByIdAndOrganizerId(String id, String organizerId);
}
