package main;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Booking {

    private String firstName;
    private String lastName;
    private String phone;
    private LocalDate date;
    private int id;

    public Booking(String firstName, String lastName, String phone, LocalDate date, int id) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.date = date;
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
    public String getClientName() {
        return firstName + " " + lastName;
    }

    public String getPhone() {
        return phone;
    }

    public LocalDate getDate() {
        return date;
    }
    public int getId() {
        return id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        return "Имя клиента: " + firstName + " " + lastName
                + ", Номер телефона: " + phone + ", Дата: " + date.format(formatter);
    }
}