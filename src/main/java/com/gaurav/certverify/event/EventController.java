package com.gaurav.certverify.event;

import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }
@PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventResponse create(Authentication auth, @Valid @RequestBody EventRequest request){
        return eventService.create(auth.getName(), request);
    }
    @GetMapping
    public List<EventResponse> list (Authentication auth){

        return eventService.list(auth.getName());
    }
    @GetMapping("/{id}")
    public EventResponse get(Authentication auth, @PathVariable String id) {
        return eventService.get(auth.getName(), id);
    }
    @PutMapping("/{id}")
    public EventResponse update(Authentication auth, @PathVariable String id,
                                @Valid @RequestBody EventRequest request) {
        return eventService.update(auth.getName(), id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(Authentication auth, @PathVariable String id) {
        eventService.delete(auth.getName(), id);
    }
}
