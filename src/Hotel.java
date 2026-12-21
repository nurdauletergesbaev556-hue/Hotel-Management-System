// весь основной структура добвление,удаление,как найти,как рассчитать

public class Hotel {

    private HotelRoom[] rooms;
    private int count;

    public Hotel(int capacity) {//Чтобы не создать отель с отрицательной вместимостью.
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }

        rooms = new HotelRoom[capacity];
        count = 0;
    }

    public void addRoom(HotelRoom room) {
        if (room == null) {// не позволить добавить пустое значение
            throw new IllegalArgumentException("Room cannot be null");
        }

        if (count == rooms.length) { //проверяет число номеров, полно или нет
            System.out.println("Hotel is full!");
            return;
        }

        rooms[count] = room;
        count++;// добавляет в массив
    }

    public HotelRoom findRoomById(int id) {// чтобы найти комнату
        for (int i = 0; i < count; i++) { // перебирает все комнаты чтобы найти нужную
            if (rooms[i].getId() == id) {
                return rooms[i];
            }
        }

        return null;
    }

    public boolean removeRoomById(int id) {// а это для удалить комнату по ID
         for (int i = 0; i < count; i++) {// ищем комнату с нужным ID
            if (rooms[i].getId() == id) {

                for (int j = i; j < count - 1; j++) {// переполняет строку,сдвигает
                    rooms[j] = rooms[j + 1];
                }

                rooms[count - 1] = null;
                count--;// уменшает комнату, потому что мы удалили его

                return true;// это значит что комната успешно удалено
            }
        }

        return false;// комната не найдено с таким ID
    }

    public int getAvailableRoomsCount() { //Подсчёт свободных комнат
        int availableCount = 0;

        for (int i = 0; i < count; i++) {//перебирает все комнаты
            if (rooms[i].isAvailable()) {// проверяет свободно или нет
                availableCount++;// если да тогда увеличиваем
            }
        }

        return availableCount;// возвращает итоговые число свободных комнат
    }

    public double getAverageRoomPrice() {// средная цена комнат
        if (count == 0) {// проверяет есть ли комната,если нет то возвращает 0
            return 0;
        }

        double total = 0;//новая переменная для общих сумм

        for (int i = 0; i < count; i++) {
            total += rooms[i].getPrice();// прибавляет цену каждой комнаты к общей сумме
        }

        return total / count;// и общий результату делим но число комнат и выйдет AVG
    }

    public void printAvailableRooms() {//показывает только те комнаты, которые доступны для бронирования.
        for (int i = 0; i < count; i++) {// перебирает все комнаты чтобы проверят
            if (rooms[i].isAvailable()) {// своодно ли текущая комната
                System.out.println(rooms[i]);//результат, выводит комнату если свободна
            }
        }
    }


}

