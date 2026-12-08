package ru.freejam.ege.data

/** Structural stub of the 27 exam tasks: number, level, time and points from the official 2027 spec. */
data class TaskStub(
    val number: Int,
    val level: String,
    val minutes: Int,
    val points: Int,
    val topic: String,
)

val ExamTasks: List<TaskStub> = listOf(
    TaskStub(1, "Б", 3, 1, "Схема дорог и таблица"),
    TaskStub(2, "Б", 3, 1, "Таблица истинности"),
    TaskStub(3, "Б", 3, 1, "Базы данных"),
    TaskStub(4, "Б", 2, 1, "Условие Фано"),
    TaskStub(5, "Б", 4, 1, "Анализ алгоритмов"),
    TaskStub(6, "Б", 4, 1, "Черепаха и целые точки"),
    TaskStub(7, "Б", 5, 1, "Изображения и звук"),
    TaskStub(8, "Б", 4, 1, "Комбинаторика"),
    TaskStub(9, "Б", 6, 1, "Электронные таблицы"),
    TaskStub(10, "Б", 3, 1, "Поиск в тексте"),
    TaskStub(11, "П", 3, 1, "Количество информации"),
    TaskStub(12, "П", 6, 1, "Машина Тьюринга"),
    TaskStub(13, "П", 3, 1, "IP-адреса и маски"),
    TaskStub(14, "П", 3, 1, "Системы счисления"),
    TaskStub(15, "П", 3, 1, "Логика и множества"),
    TaskStub(16, "П", 5, 1, "Рекурсивные функции"),
    TaskStub(17, "П", 14, 1, "Пары и тройки чисел"),
    TaskStub(18, "П", 8, 1, "Робот-сборщик монет"),
    TaskStub(19, "Б", 6, 1, "Теория игр: 1-й ход"),
    TaskStub(20, "П", 8, 1, "Теория игр: 2-й ход"),
    TaskStub(21, "В", 11, 1, "Теория игр: стратегия"),
    TaskStub(22, "П", 7, 1, "Параллельные процессы"),
    TaskStub(23, "П", 8, 1, "Программы исполнителя"),
    TaskStub(24, "В", 18, 1, "Обработка строк"),
    TaskStub(25, "В", 20, 1, "Делители и маски чисел"),
    TaskStub(26, "В", 35, 2, "Обработка данных"),
    TaskStub(27, "В", 40, 2, "Кластеры и расстояния"),
)

/** Sheet for a task number, or null if the task has no written sheet yet. */
fun taskSheet(number: Int): Cheatsheet? = when (number) {
    1 -> Task1Sheet
    2 -> Task2Sheet
    3 -> Task3Sheet
    4 -> Task4Sheet
    5 -> Task5Sheet
    6 -> Task6Sheet
    7 -> Task7Sheet
    8 -> Task8Sheet
    9 -> Task9Sheet
    10 -> Task10Sheet
    11 -> Task11Sheet
    12 -> Task12Sheet
    13 -> Task13Sheet
    14 -> Task14Sheet
    15 -> Task15Sheet
    16 -> Task16Sheet
    17 -> Task17Sheet
    18 -> Task18Sheet
    19 -> Task19Sheet
    20 -> Task20Sheet
    21 -> Task21Sheet
    22 -> Task22Sheet
    23 -> Task23Sheet
    24 -> Task24Sheet
    25 -> Task25Sheet
    26 -> Task26Sheet
    27 -> Task27Sheet
    else -> null
}
