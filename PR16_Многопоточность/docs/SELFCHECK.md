# Результаты граничных проверок — PR16 (Многопоточность)

Файл SelfCheck.java содержит 8 проверок, все пройдены успешно (8/8).

| № | Проверка | Что подтверждает | Результат |
|---|---|---|---|
| 1 | Все корректные документы | successCount = N, errors = 0 | OK |
| 2 | Один повреждённый | successCount = N-1, errors = 1 | OK |
| 3 | Все повреждённые | successCount = 0, errors = N | OK |
| 4 | Пустой список | successCount = 0, errors = 0 | OK |
| 5 | Размер пула = 4 (вариант 4) | Корректная конфигурация | OK |
| 6 | Размер пула = 0 | IllegalArgumentException | OK |
| 7 | Размер пула = 9 | IllegalArgumentException (макс 8) | OK |
| 8 | Null-список | IllegalArgumentException | OK |

**Нижняя граница:** размер пула = 1 — разрешено.
**Верхняя граница:** размер пула = 8 — разрешено; 9 — запрещено.
**Пустое/отсутствующее значение:** null в documents — IllegalArgumentException.
**Неверный формат:** пул 0 или 9 — IllegalArgumentException.
**Повтор/конфликт:** агрегация через AtomicInteger и ConcurrentHashMap — без гонок.