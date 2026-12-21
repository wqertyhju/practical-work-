# SELFCHECK — PR12 (Stream API)

SelfCheck проверяет 6 сценариев:

1. topSales — топ-2 по убыванию суммы (S3, S2).
2. maxSale — максимальная продажа (S3).
3. maxSale на пустом списке — Optional.empty().
4. totalsByManager — сумма по менеджерам (Иван 25000, Петр 15000, Анна 7000).
5. averageByRegion — средняя по региону СПб (11000).
6. sortByAmountThenId — сортировка по сумме убыв., затем по ID возр.

Ожидаемый результат: Пройдено: 6, Провалено: 0.