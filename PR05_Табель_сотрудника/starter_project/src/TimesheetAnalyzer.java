public class TimesheetAnalyzer {

    public static final int DAYS_IN_WEEK = 5;
    public static final int MAX_HOURS_PER_DAY = 16;
    public static final int NORMAL_HOURS_PER_DAY = 8;
    public static final int NORMAL_HOURS_PER_WEEK = 40;

    // TODO A1: Преобразовать и проверить каждый элемент
    public int[] parseHours(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Ошибка: строка не может быть пустой.");
        }

        String[] parts = input.split(";", -1);
        if (parts.length != DAYS_IN_WEEK) {
            throw new IllegalArgumentException("Ошибка: ожидалось ровно " + DAYS_IN_WEEK + " значений, получено " + parts.length);
        }

        int[] hours = new int[DAYS_IN_WEEK];
        for (int i = 0; i < parts.length; i++) {
            String part = parts[i].trim();
            if (part.isEmpty()) {
                throw new IllegalArgumentException("Ошибка в позиции " + (i + 1) + ": значение отсутствует.");
            }

            int value;
            try {
                value = Integer.parseInt(part);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Ошибка в позиции " + (i + 1) + ": '" + part + "' не является целым числом.");
            }

            if (value < 0 || value > MAX_HOURS_PER_DAY) {
                throw new IllegalArgumentException("Ошибка в позиции " + (i + 1) + ": значение " + value + " выходит за пределы [0, " + MAX_HOURS_PER_DAY + "].");
            }

            hours[i] = value;
        }
        return hours;
    }

    public int total(int[] hours) {
        int sum = 0;
        for (int h : hours) {
            sum += h;
        }
        return sum;
    }

    public double average(int[] hours) {
        if (hours == null || hours.length == 0) return 0.0;
        return (double) total(hours) / hours.length;
    }

    public int overtimeDays(int[] hours) {
        int count = 0;
        for (int h : hours) {
            if (h > NORMAL_HOURS_PER_DAY) {
                count++;
            }
        }
        return count;
    }

    public int weeklyOvertime(int[] hours) {
        int total = total(hours);
        return Math.max(0, total - NORMAL_HOURS_PER_WEEK);
    }
}
