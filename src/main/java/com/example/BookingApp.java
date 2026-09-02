package com.example;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class BookingApp {
    static BookingService bookingService = new BookingService();
    static Scanner input = new Scanner(System.in);
    static boolean isActive = true;
    // Запуск программы
    public void run() {

        while(isActive){
            System.out.println("Добро пожаловать");

            showMenu();

            System.out.print("Выберите пункт: ");

            int choice = readInteger();

            switch (choice) {
                case 1 -> addRecord();
                case 2 -> showRecord();
                case 3 -> removeRecord();
                case 4 -> findRecord();
                case 5 -> changeRecord();
                case 6 -> exit();
                default -> System.out.println("Такого пункта нет.");
            }
        }
    }
    // Меню
    public static void showMenu(){
        System.out.println("""
                1. Добавить запись.
                2. Показать записи.
                3. Удаление записи.
                4. Найти записи.
                5. Изменение записей.
                6. Выход.
                """);
    }
    public static void contextMenu(Booking booking) {
        System.out.println("""
                Что хотите сделать
                
                1. Изменить запись.
                2. Удалить запись.
                """);
        System.out.print("Выберите пункт: ");
        int choice = readInteger();
        switch (choice) {
            case 1 -> updateMenu(booking);
            case 2 -> {
                bookingService.removeBooking(booking);
                System.out.println("Запись удалена.");
            }
            default -> System.out.println("Такого пункта нет.");
        }
    }
    public static void updateMenu(Booking booking) {
        boolean flag = true;
        while (flag) {
            System.out.println(booking.toString());
            System.out.println(""" 
                    Что хотите изменить
                    
                    1. Изменить Имя/Фамилию.
                    2. Изменить номер телефона.
                    3. Изменить дату.
                    4. Закончить изменения.
                    """);
            System.out.print("Выберите пункт: ");
            int choice = readInteger();
            switch (choice) {
                case 1 -> changeClientNameMenu(booking);
                case 2 -> changeClientPhone(booking);
                case 3 -> changeClientDate(booking);
                case 4 -> flag = false;
                default -> System.out.println("Такого пункта нет.");
            }
        }
    }
    public static void changeClientNameMenu(Booking booking) {
        boolean flag = true;
        while (flag) {
            System.out.println(booking.getClient().getClientName());
            System.out.println(""" 
                    Что хотите изменить
                    
                    1. Изменить Имя.
                    2. Изменить Фамилию.
                    3. Изменить Имя и Фамилию.
                    4. Закончить изменения.
                    """);
            System.out.print("Выберите пункт: ");
            int choice = readInteger();
            switch (choice) {
                case 1 -> changeClientFirstName(booking);
                case 2 -> changeClientLastName(booking);
                case 3 -> changeClientName(booking);
                case 4 -> flag = false;
                default -> System.out.println("Такого пункта нет.");
            }
        }
    }
    // Добавление записи в список com.example.BookingService
    public static void addRecord() {
        System.out.print("Укажите Имя: ");
        String firstName = input.nextLine().trim();
        System.out.print("Укажите Фамилию: ");
        String lastName = input.nextLine().trim();
        System.out.print("Укажите номер телефона: ");
        String phone = normalizeNumber(input.nextLine().trim());
        boolean isSuccess = false;
        do {
            LocalDate date = readDate();
            if (!date.isBefore(LocalDate.now())) {
                if (bookingService.isDateAvailable(date)) {
                    bookingService.addBooking(firstName, lastName, phone, date);
                    System.out.println("Благодарим за запись.");
                    isSuccess = true;
                } else {
                    System.out.println("Это время уже занято.");
                }
            } else {
                System.out.println("Дата не может быть в прошлом");
            }
        }
        while (!isSuccess);
    }
    // Показывает запись из списка в com.example.BookingService
    public static void showRecord(){
        List<Booking> bookings = bookingService.getBookings();
        int index = 1;
        if(bookingService.hasBookings()) {
            for (Booking booking : bookings) {
                System.out.println(index + ". " + booking);
                index++;
            }
        }
        else {
            System.out.println("Записей нету.");
        }
    }

    // Удаление записи
    public static void removeRecord() {
        if (bookingService.hasBookings()) {
            showRecord();
           List<Booking> bookings = bookingService.getBookings();
            System.out.print("Укажите какую запись хотите удалить: ");
            int index = readIndex(bookings.size());
            Booking delBooking = bookings.get(index - 1);
            if (bookingService.removeBooking(delBooking)) {
                System.out.println("Запись удачно удалена.");
            } else {
                System.out.println("Такой записи нет.");
            }
        }
        else {
            System.out.println("Записей нету.");
        }
    }
    //Поиск записей
    public static void findRecord() {
        int indexList = 1;
        if (bookingService.hasBookings()) {
            System.out.print("Введите имя клиента: ");
            String name = input.nextLine().trim();
            List<Booking> foundBookings = bookingService.searchClient(name);
                if (!foundBookings.isEmpty()){
                    for(Booking booking : foundBookings) {
                    System.out.println(indexList + ". " + booking);
                    indexList++;
                    }
                    System.out.print("Выберите запись: ");
                    int index = readIndex(foundBookings.size());
                    Booking booking = foundBookings.get(index - 1);
                    contextMenu(booking);
                }
                else {
                System.out.println("Никого не найдено");
                }
        }
        else{
            System.out.println("Записей нету.");
        }
    }
    // Изменение записи из всего списка записей
    public static void changeRecord() {
        if (bookingService.hasBookings()) {
            showRecord();
            List<Booking> bookings = bookingService.getBookings();
            System.out.print("Выберите запись: ");
            int index = readIndex(bookings.size());
            Booking booking = bookings.get(index - 1);
            updateMenu(booking);
        }
        else{
            System.out.println("Записей нету.");
        }
    }
    // Проверка даты
    public static LocalDate readDate(){
        LocalDate date = null;
        do {
            System.out.print("Укажите дату [dd.MM.yyyy]: ");
            try {
                date = bookingService.parseDate(input.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Неверная дата или формат. Попробуйте ещё раз.");
            }
        }
        while (date == null);
        return date;
    }
    public static int readInteger(){
        while (true) {
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Введите число: ");
            }
        }
    }
    public static int readIndex(int size){
       int index;
        do{
            index = readInteger();
            if(index < 1 || index > size){
                System.out.print("Такой записи нет. Повторите попытку: ");
            }
        }
        while (index < 1 || index > size);
        return index;
    }
    // Преобразует номер в польский стандарт
    public static String normalizeNumber(String phone) {
        if (phone == null) return "";
        String digits = phone.replaceAll("\\D", "");
        if (digits.length() == 11 && digits.startsWith("48")) {
            digits = digits.substring(2); // Отрезаем "48"
        }
        else if (digits.length() == 13 && digits.startsWith("0048")) {
            digits = digits.substring(4);
        }
        if (digits.length() == 9) {
            return "+48" + digits;
        }
        return phone;
    }

    public static void changeClientFirstName(Booking booking) {
        System.out.print("Укажите Имя: ");
        String firstName = input.nextLine().trim();
        bookingService.updateFirstName(booking, firstName);
        System.out.println("Имя изменено.");
    }
    public static void changeClientLastName(Booking booking) {
        System.out.print("Укажите Фамилию: ");
        String lastName = input.nextLine().trim();
        bookingService.updateLastName(booking, lastName);
        System.out.println("Фамилия изменена.");
    }
    public static void changeClientName(Booking booking) {
        System.out.print("Укажите Имя: ");
        String firstName = input.nextLine().trim();
        System.out.print("Укажите Фамилию: ");
        String lastName = input.nextLine().trim();
        bookingService.updateClientName(booking, firstName, lastName);
        System.out.println("Имя и Фамилия изменены.");
    }
    public static void changeClientPhone(Booking booking) {
        System.out.print("Укажите номер телефона: ");
        String phone = normalizeNumber(input.nextLine().trim());
        bookingService.updatePhone(booking, phone);
        System.out.println("Номер телефона изменён.");
    }
    public static void changeClientDate(Booking booking) {
        boolean isSuccess = false;
        do {
            LocalDate date = readDate();
            if (!date.isBefore(LocalDate.now())) {
                if (bookingService.updateDate(booking, date)) {
                    System.out.println("Дата изменена.");
                    isSuccess = true;
                } else {
                    System.out.println("Это время уже занято.");
                }
            } else {
                System.out.println("Дата не может быть в прошлом");
            }
        }
        while (!isSuccess);
    }
    // Выход
    public static void exit(){
        System.out.println("Хорошего дня, до свидания.");
        isActive = false;
    }
}
