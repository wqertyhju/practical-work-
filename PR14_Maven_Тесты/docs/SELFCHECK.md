# Результаты граничных проверок — PR14 (Maven, JUnit 5)

## SelfCheck (ручные проверки): 6/6

| № | Проверка | Результат |
|---|---|---|
| 1 | Типовой расчёт (100000, 50, 5, 10) | OK |
| 2 | Граница KPI 25.0 — базовый | OK |
| 3 | KPI 25.01 — повышенный | OK |
| 4 | KPI 24.99 — базовый | OK |
| 5 | Отрицательная зарплата — IllegalArgumentException | OK |
| 6 | Отрицательный KPI — IllegalArgumentException | OK |

## JUnit 5: 14 тестов успешно, 0 провалено

- 	ypicalCalculation — OK
- kpiBoundary25Base — OK
- kpiBoundary25High — OK
- kpiBoundary2499Base — OK
- kpi80High — OK
- 
egativeSalaryThrows — OK
- 
egativeKpiThrows — OK
- invalidRatingThrows — OK
- 
ullPerformanceThrows — OK
- zeroExperience — OK
- parameterizedKpi (4 набора) — OK

**Нижняя граница:** salary = 0, KPI = 0, rating = 1, years = 0 — разрешено (при корректных значениях).
**Верхняя граница:** rating = 5 — разрешено; 6 — IllegalArgumentException.
**Пустое/отсутствующее значение:** null в calculate — IllegalArgumentException.
**Неверный формат:** отрицательные значения — IllegalArgumentException.
**Повтор/конфликт:** не применимо (расчёт детерминирован).