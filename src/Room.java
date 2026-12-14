import java.util.Objects;

public class Room {
    private final int number;
    private final String type;
    private final int capacity;
    private final long pricePerNightKopecks;
    private final boolean free;

    public Room(int number, String type, int capacity,
                long pricePerNightKopecks, boolean free) {
        if (number <= 0) {
            throw new IllegalArgumentException("Номер комнаты должен быть больше 0");
        }
        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("Тип комнаты не должен быть пустым");
        }
        if (capacity < 1 || capacity > 6) {
            throw new IllegalArgumentException("Вместимость должна быть от 1 до 6");
        }
        if (pricePerNightKopecks <= 0) {
            throw new IllegalArgumentException("Цена за ночь должна быть больше 0");
        }

        this.number = number;
        this.type = type;
        this.capacity = capacity;
        this.pricePerNightKopecks = pricePerNightKopecks;
        this.free = free;
    }

    public int getNumber() {
        return number;
    }

    public String getType() {
        return type;
    }

    public int getCapacity() {
        return capacity;
    }

    public long getPricePerNightKopecks() {
        return pricePerNightKopecks;
    }

    public boolean isFree() {
        return free;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Room)) {
            return false;
        }
        Room other = (Room) obj;
        return number == other.number;
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }

    @Override
    public String toString() {
        return "Room{" +
                "number=" + number +
                ", type=" + type +
                ", capacity=" + capacity +
                ", pricePerNightKopecks=" + pricePerNightKopecks +
                ", free=" + free +
                '}';
    }
}
