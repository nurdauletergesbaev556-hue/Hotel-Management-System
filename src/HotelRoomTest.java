 public class HotelRoomTest {
    public static void main(String[] args) {

            HotelRoom room = new HotelRoom(999, 200000);// проверяет создание комнаты, цену, бронирование, освобождение, расчет

            check("Room created", room.getRoomNumber() == 999);//создает
            check("Price correct", room.getPrice() == 200000);//проверяет
            check("Room available", room.isAvailable());//тоже

            check("Booking works", room.bookRoom());//бронирует
            check("Room is booked", !room.isAvailable());//проверяет

            check("Release works", room.releaseRoom());//освобождает
            check("Room is available", room.isAvailable());//проверяет

            check("Price for 2 nights",//считаем
                    room.calculatePriceForNights(2) == 400000);

            try {
                new HotelRoom(0, 200000);
                check("Invalid room number", false);
            } catch (IllegalArgumentException e) {
                check("Invalid room number", true);
            }
        }
        // последний проверка теста
        public static void check(String name, boolean result) {
            if (result) {
                System.out.println("PASS: " + name);
            } else {
                System.out.println("FAIL: " + name);
            }
        }
    }