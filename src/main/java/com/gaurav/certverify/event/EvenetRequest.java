package com.gaurav.certverify.event;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class EvenetRequest {

    @NotBlank(message = "Title is required")
    @Size(max =150, message  = "Title must be at most 150 characters" )
    private String title;

    @NotBlank(message = "Issuer Name is required")
    @Size(max =150, message  = "Issuer name must be at most 150 characters" )
    private String issuerName;

    @NotNull(message = "Event date is required")
    private String eventDate;

    @Size(max =400, message  = "Description must be at most 400 characters" )
    private String description;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIssuerName() {
        return issuerName;
    }

    public void setIssuerName(String issuerName) {
        this.issuerName = issuerName;
    }

    public String getEventDate() {
        return eventDate;
    }

    public void setEventDate(String eventDate) {
        this.eventDate = eventDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
