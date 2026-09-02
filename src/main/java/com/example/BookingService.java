package com.example;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BookingService {
    private final List<Booking> bookings = new ArrayList<>();
    private int nextId = 1;

    // Берёт список записей
    public List<Booking> getBookings() {
        return Collections.unmodifiableList(bookings);
    }
    // Добавляет в список запись
    public void addBooking(String firstName, String lastName, String phone, LocalDate date) {
        bookings.add(new Booking(new Client(firstName, lastName, phone), date, nextId++));
    }

    // Удаление записи из списка
    public boolean removeBooking(Booking booking) {
        return bookings.remove(booking);
    }
    //Проводит поиск и добавляет в список найденных
    public List<Booking> searchClient (String searchText) {
        List<Booking> foundBookings = new ArrayList<>();
        String[] searches = searchText.trim().split("\\s+");
        for (Booking booking : bookings) {
            boolean matches = true;
            for (String search : searches) {
                if (!booking.getClient().getClientName().toLowerCase().contains(search.toLowerCase())) {
                    matches = false;
                    break;
                }
            }
            if (matches) {
                    foundBookings.add(booking);
                }
            }
        return Collections.unmodifiableList(foundBookings);
    }
    //Преобразует строку в Дату
    public LocalDate parseDate(String date) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.uuuu").withResolverStyle(ResolverStyle.STRICT);
        return LocalDate.parse(date, formatter);
    }
    //Проверяет свободна ли Дата
    public boolean isDateAvailable(LocalDate date) {
            for(Booking booking : bookings) {
                if(booking.getDate().equals(date))
                    return false;
            }
            return true;
    }
    public void updateClientName(Booking booking, String firstName, String lastName) {
        booking.getClient().setFirstName(firstName);
        booking.getClient().setLastName(lastName);
    }
    public void updateFirstName(Booking booking, String firstName) {
        booking.getClient().setFirstName(firstName);
    }
    public void updateLastName(Booking booking, String lastName) {
        booking.getClient().setLastName(lastName);
    }
    public void updatePhone(Booking booking, String phoneNumber) {
        booking.getClient().setPhone(phoneNumber);
    }
    public boolean updateDate(Booking booking, LocalDate date) {
        for(Booking other : bookings) {
            if(other != booking && other.getDate().equals(date)) {
                return false;
            }
        }
        booking.setDate(date);
        return true;
    }

    //Проверяет не пустой ли список
    public boolean hasBookings() {
        return !bookings.isEmpty();
    }
}
