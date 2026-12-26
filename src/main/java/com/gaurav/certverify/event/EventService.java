package com.gaurav.certverify.event;

import com.gaurav.certverify.organizer.Organizer;
import com.gaurav.certverify.organizer.OrganizerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final OrganizerRepository organizerRepository;

    public EventService(EventRepository eventRepository, OrganizerRepository organizerRepository) {
        this.eventRepository = eventRepository;
        this.organizerRepository = organizerRepository;
    }

    public EventResponse create(String email, EventRequest request) {
        Organizer organizer = findOrganizer(email);

        Event event = new Event();
        event.setOrganizerId(organizer.getId());
        event.setTitle(request.getTitle().trim());
        event.setIssuerName(request.getIssuerName().trim());
        event.setEventDate(request.getEventDate());
        event.setDescription(request.getDescription());

        return toResponse(eventRepository.save(event));
    }

    public List<EventResponse> list(String email) {
        Organizer organizer = findOrganizer(email);
        return eventRepository.findByOrganizerId(organizer.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public EventResponse get(String email, String eventId) {
        Organizer organizer = findOrganizer(email);
        Event event = eventRepository.findByIdAndOrganizerId(eventId, organizer.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found"));
        return toResponse(event);
    }

    private Organizer findOrganizer(String email) {
        return organizerRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Organizer not found"));
    }

    private EventResponse toResponse(Event e) {
        return new EventResponse(e.getId(), e.getTitle(), e.getIssuerName(),
                e.getEventDate(), e.getDescription());
    }
}