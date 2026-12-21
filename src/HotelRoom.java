// главный лист, весь основной fields,конструктуры, наши проверки и условия

import java.util.Scanner;
public class HotelRoom {
    private int id; // ID number of each room
    private int roomNumber; // number of room
    private double price; // room price
    private boolean available; // free or busy


    // our constructur
    private static int nextId = 1;

    public HotelRoom(int roomNumber, double price) {
        //valuadation чтобы проверять
        if (roomNumber <= 0) {
            throw new IllegalArgumentException("Room number must be only positive");
        }

        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }

        this.id = nextId++;
        this.roomNumber = roomNumber;
        this.price = price;
        this.available = true;
    }


    public HotelRoom(int roomNumber){
        this(roomNumber, 25000);
    }


    //Getter обьекттин ишиндеги акпаратты алу ушин колданамыз
    public int getId() {
        return id;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }
    //Setter обьектинин ишиндеги акпаратты озгерту ушин колданамыз

    public void setRoomNumber(int roomNumber) {
        if (roomNumber <= 0) {
            throw new IllegalArgumentException("Room number must be positive");
        }

        this.roomNumber = roomNumber;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }

        this.price = price;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }


    @Override
    public String toString() { // а этот строка покажет нам инфу внутри обьекта
        return "ID: " + id +
                ", Room number: " + roomNumber +
                ", Price: " + price +
                ", Available: " + available;
    }

    public boolean bookRoom() { // забронировать номера, проверяет свободно или нет
        if (available) {
            available = false;// то комната свободная
            return true;
        }

        return false;
    }
    public boolean releaseRoom() {
        if (!available) { // комната занята
            available = true;
            return true;
        }

        return false;
    }

    public double calculatePriceForNights(int nights) {
        if (nights <= 0) {
            throw new IllegalArgumentException(" Nights cannot be negative or zero ");// new функ чтобы создать обьект в java
        }// IllegalArgumentException it is our Exeption(кате жагдай)class

        return price * nights;
    }






}









