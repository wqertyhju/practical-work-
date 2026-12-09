import java.time.Duration;
import java.time.LocalDateTime;

public class Booking {
    public static final long MIN_DURATION_MINUTES = 15;
    public static final long MAX_DURATION_MINUTES = 25 * 60; // Вариант 4: максимум 25 часов

    private final String id;
    private final String roomId;
    private final LocalDateTime start;
    private final LocalDateTime end;

    public Booking(String id, String roomId, LocalDateTime start, LocalDateTime end) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("ID бронирования не может быть пустым");
        if (roomId == null || roomId.trim().isEmpty()) throw new IllegalArgumentException("ID комнаты не может быть пустым");
        if (start == null || end == null) throw new IllegalArgumentException("Даты не могут быть null");
        if (!end.isAfter(start)) throw new IllegalArgumentException("Время окончания должно быть строго позже времени начала");

        long minutes = Duration.between(start, end).toMinutes();
        if (minutes < MIN_DURATION_MINUTES) {
            throw new IllegalArgumentException("Длительность меньше минимальной (" + MIN_DURATION_MINUTES + " мин)");
        }
        if (minutes > MAX_DURATION_MINUTES) {
            throw new IllegalArgumentException("Длительность больше максимальной (" + (MAX_DURATION_MINUTES / 60) + " ч)");
        }

        this.id = id;
        this.roomId = roomId;
        this.start = start;
        this.end = end;
    }

    public String getId() { return id; }
    public String getRoomId() { return roomId; }
    public LocalDateTime getStart() { return start; }
    public LocalDateTime getEnd() { return end; }

    public Duration duration() { return Duration.between(start, end); }
}