// в этом листе мы проверяем результаты, введем значение и проверим, работает ли оно, общм print and output мәндері

public class Main{
    public static void main (String[] args){
        HotelRoom room1 = new HotelRoom(8,25000);
        HotelRoom room2 = new HotelRoom(19,60000);
        HotelRoom room3 = new HotelRoom(27,150000);
        HotelRoom room4 = new HotelRoom(25);


        // здесь мы бронироваем и его общая сумма
        System.out.println(room1);
        System.out.println(room2);
        System.out.println(room3);
        System.out.println(room4);

        System.out.println("Rooms created successfully!");



        System.out.println("Booking room 1:");
        System.out.println(room1.bookRoom());

        System.out.println("Room 1 after booking:");
        System.out.println(room1);

        System.out.println("Releasing room 1:");
        System.out.println(room1.releaseRoom());

        System.out.println("Room 1 after release:");
        System.out.println(room1);

        System.out.println("Price for 3 nights:");
        System.out.println(room1.calculatePriceForNights(3));

        // добавление комнат
        Hotel hotel = new Hotel(10);

        hotel.addRoom(room1);
        hotel.addRoom(room2);
        hotel.addRoom(room3);
        hotel.addRoom(room4);

        System.out.println(hotel.findRoomById(room1.getId()));

        // проверяем удаление комнату
        System.out.println("Removing room:");
        System.out.println(hotel.removeRoomById(room1.getId()));

        System.out.println("Searching for room:");
        System.out.println(hotel.findRoomById(room1.getId()));

        // проверяем свободных комнат
        System.out.println("Available rooms:");
        System.out.println(hotel.getAvailableRoomsCount());

        // проверяем средную цену
        System.out.println("Average room price:");
        System.out.println(hotel.getAverageRoomPrice());

        // проверяет тольк свободные комнаты
        System.out.println("All available rooms:");
        hotel.printAvailableRooms();
    }


}