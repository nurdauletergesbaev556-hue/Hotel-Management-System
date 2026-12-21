 public class HotelTest {

        public static void main(String[] args) {

            Hotel hotel = new Hotel(3);

            HotelRoom room1 = new HotelRoom(10, 20000);
            HotelRoom room2 = new HotelRoom(20, 30000);

            hotel.addRoom(room1);
            hotel.addRoom(room2);

            // добавление, поиск и удаление комнат,
            // подсчёт свободных комнат и средней цены,

            check("Room added", hotel.findRoomById(room1.getId()) == room1);

            check("Two rooms available",
                    hotel.getAvailableRoomsCount() == 2);

            check("Average price correct",
                    hotel.getAverageRoomPrice() == 25000);

            room1.bookRoom();

            check("Available count after booking",
                    hotel.getAvailableRoomsCount() == 1);

            check("Room removed",
                    hotel.removeRoomById(room1.getId()));

            check("Room not found after removing",
                    hotel.findRoomById(room1.getId()) == null);

            check("Second room still exists",
                    hotel.findRoomById(room2.getId()) == room2);

            check("Cannot remove missing room",
                    !hotel.removeRoomById(room1.getId()));
        }

        public static void check(String name, boolean result) {
            if (result) {
                System.out.println("PASS: " + name);
            } else {
                System.out.println("FAIL: " + name);
            }
        }
    }
