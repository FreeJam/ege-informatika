package ru.freejam.ege.data

/** Structural stub of the 27 exam tasks: number, level, time and points from the official 2027 spec. */
data class TaskStub(val number: Int, val level: String, val minutes: Int, val points: Int)

val ExamTasks: List<TaskStub> = listOf(
    TaskStub(1, "Б", 3, 1), TaskStub(2, "Б", 3, 1), TaskStub(3, "Б", 3, 1),
    TaskStub(4, "Б", 2, 1), TaskStub(5, "Б", 4, 1), TaskStub(6, "Б", 4, 1),
    TaskStub(7, "Б", 5, 1), TaskStub(8, "Б", 4, 1), TaskStub(9, "Б", 6, 1),
    TaskStub(10, "Б", 3, 1), TaskStub(11, "П", 3, 1), TaskStub(12, "П", 6, 1),
    TaskStub(13, "П", 3, 1), TaskStub(14, "П", 3, 1), TaskStub(15, "П", 3, 1),
    TaskStub(16, "П", 5, 1), TaskStub(17, "П", 14, 1), TaskStub(18, "П", 8, 1),
    TaskStub(19, "Б", 6, 1), TaskStub(20, "П", 8, 1), TaskStub(21, "В", 11, 1),
    TaskStub(22, "П", 7, 1), TaskStub(23, "П", 8, 1), TaskStub(24, "В", 18, 1),
    TaskStub(25, "В", 20, 1), TaskStub(26, "В", 35, 2), TaskStub(27, "В", 40, 2),
)
