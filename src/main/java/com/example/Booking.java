package com.example;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Booking {

    private final Client client;
    private LocalDate date;
    private final int id;

    public Booking(Client client, LocalDate date, int id) {
        this.client = client;
        this.date = date;
        this.id = id;
    }
    public Client getClient() {
        return client;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        return client + ", Дата: " + date.format(formatter);
    }
}