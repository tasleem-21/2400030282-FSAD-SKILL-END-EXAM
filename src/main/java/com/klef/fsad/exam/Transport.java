package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "transport")
public class Transport 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @Temporal(TemporalType.DATE)
    private Date date;

    private String status;

    private String source;
    private String destination;
    private double fare;

    // Constructors
    public Transport() {}

    public Transport(String name, Date date, String status, String source, String destination, double fare) 
    {
        this.name = name;
        this.date = date;
        this.status = status;
        this.source = source;
        this.destination = destination;
        this.fare = fare;
    }

    // Getters & Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public Date getDate() { return date; }
    public String getStatus() { return status; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public double getFare() { return fare; }

    public void setName(String name) { this.name = name; }
    public void setDate(Date date) { this.date = date; }
    public void setStatus(String status) { this.status = status; }
    public void setSource(String source) { this.source = source; }
    public void setDestination(String destination) { this.destination = destination; }
    public void setFare(double fare) { this.fare = fare; }
}