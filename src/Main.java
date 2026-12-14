public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel();

        Room room101 = new Room(101, "Стандарт", 2, 350000, true);
        Room room102 = new Room(102, "Стандарт", 2, 370000, false);
        Room room201 = new Room(201, "Люкс", 4, 750000, true);
        Room room202 = new Room(202, "Люкс", 3, 680000, true);
        Room room301 = new Room(301, "Семейный", 6, 900000, true);
        Room room302 = new Room(302, "Семейный", 5, 850000, false);

        hotel.add(room101);
        hotel.add(room102);
        hotel.add(room201);
        hotel.add(room202);
        hotel.add(room301);
        hotel.add(room302);

        System.out.println("Все номера:");
        hotel.getAll().forEach(System.out::println);

        System.out.println("\nПоиск номера 201:");
        System.out.println(hotel.findByNumber(201).orElse(null));

        System.out.println("\nСвободные номера для 3 гостей (от дешёвых к дорогим):");
        System.out.println(hotel.freeNumbersFor(3));

        System.out.println("\nГруппировка по типу:");
        hotel.groupByType().forEach((type, rooms) ->
                System.out.println(type + ": " + rooms)
        );

        System.out.println("\nУдаление номера 102:");
        System.out.println("Удалён: " + hotel.remove(102));
        System.out.println("Осталось номеров: " + hotel.getAll().size());

        // Ошибочная ситуация 1: некорректные данные конструктора.
        try {
            Room invalidRoom = new Room(0, "Стандарт", 2, 350000, true);
            hotel.add(invalidRoom);
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка при создании комнаты: " + e.getMessage());
        }

        // Ошибочная ситуация 2: добавление комнаты с уже существующим номером.
        try {
            Room duplicateRoom = new Room(101, "Люкс", 3, 600000, true);
            hotel.add(duplicateRoom);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при добавлении дубликата: " + e.getMessage());
        }
    }
}
