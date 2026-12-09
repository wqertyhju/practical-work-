import java.time.LocalDateTime;

public class BookingService {
    public static final long BUFFER_MINUTES = 5; // индивидуальный буфер между бронированиями (п. 8.4)

    private final BookingRepository repository;

    public BookingService(BookingRepository repository) {
        this.repository = repository;
    }

    // Проверка доступности (без изменения репозитория)
    public boolean isAvailable(String roomId, LocalDateTime start, LocalDateTime end) {
        for (Booking existing : repository.findByRoom(roomId)) {
            if (overlapsWithBuffer(existing, start, end)) {
                return false;
            }
        }
        return true;
    }

    // Бронирование с проверками
    public Booking book(String id, String roomId, LocalDateTime start, LocalDateTime end, LocalDateTime clockNow) {
        if (start.isBefore(clockNow)) {
            throw new IllegalStateException("Нельзя бронировать время в прошлом");
        }
        if (!isAvailable(roomId, start, end)) {
            throw new IllegalStateException("Комната занята в это время (с учётом буфера " + BUFFER_MINUTES + " мин)");
        }
        Booking booking = new Booking(id, roomId, start, end);
        repository.save(booking);
        return booking;
    }

    // Логическая формула пересечения + буфер
    private boolean overlapsWithBuffer(Booking existing, LocalDateTime newStart, LocalDateTime newEnd) {
        LocalDateTime bufferedStart = newStart.minusMinutes(BUFFER_MINUTES);
        LocalDateTime bufferedEnd = newEnd.plusMinutes(BUFFER_MINUTES);
        // Конфликт: startA < endB И startB < endA
        return existing.getStart().isBefore(bufferedEnd) && bufferedStart.isBefore(existing.getEnd());
    }
}