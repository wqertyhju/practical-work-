import java.time.LocalDate;

public class BusinessTrip {
    private final String id;
    private final Employee employee;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private TripStatus status;
    private String rejectionReason;

    public BusinessTrip(String id, Employee employee, LocalDate startDate, LocalDate endDate) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("ID заявки не может быть пустым");
        if (employee == null) throw new IllegalArgumentException("Сотрудник не может быть null");
        if (startDate == null || endDate == null) throw new IllegalArgumentException("Даты не могут быть null");
        if (endDate.isBefore(startDate)) throw new IllegalArgumentException("Дата окончания не может быть раньше даты начала");
        
        this.id = id;
        this.employee = employee;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = TripStatus.DRAFT;
    }

    public TripStatus getStatus() { return status; }
    public String getRejectionReason() { return rejectionReason; }

    public void submit() {
        if (status != TripStatus.DRAFT) throw new IllegalStateException("Отправить можно только из DRAFT");
        this.status = TripStatus.SUBMITTED;
    }

    public void approve() {
        if (status != TripStatus.SUBMITTED) throw new IllegalStateException("Утвердить можно только из SUBMITTED");
        this.status = TripStatus.APPROVED;
    }

    public void reject(String reason) {
        if (status != TripStatus.SUBMITTED) throw new IllegalStateException("Отклонить можно только из SUBMITTED");
        if (reason == null || reason.trim().length() < 10) {
            throw new IllegalArgumentException("Причина отклонения должна содержать минимум 10 символов");
        }
        this.status = TripStatus.REJECTED;
        this.rejectionReason = reason;
    }

    public void cancel() {
        if (status == TripStatus.COMPLETED) throw new IllegalStateException("Нельзя отменить завершенную командировку");
        if (status == TripStatus.REJECTED) throw new IllegalStateException("Нельзя отменить отклоненную заявку");
        this.status = TripStatus.CANCELLED;
    }

    public void complete(LocalDate currentDate) {
        if (status != TripStatus.APPROVED) throw new IllegalStateException("Завершить можно только из APPROVED");
        if (currentDate == null || currentDate.isBefore(endDate)) {
            throw new IllegalStateException("Нельзя завершить командировку до даты окончания");
        }
        this.status = TripStatus.COMPLETED;
    }
}