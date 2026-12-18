package com.gaurav.certverify.event;

public class EventResponse  {

    private String id;
    private String title;
    private String issuerName;
    private String eventDate;
    private String description;

    public EventResponse(String id, String title, String issuerName, String eventDate, String description) {
        this.id = id;
        this.title = title;
        this.issuerName = issuerName;
        this.eventDate = eventDate;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getIssuerName() {
        return issuerName;
    }

    public String getEventDate() {
        return eventDate;
    }

    public String getDescription() {
        return description;
    }
}
