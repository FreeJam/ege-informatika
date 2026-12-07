package ru.freejam.ege.data

/**
 * Task 11 (information amount) — мощность алфавита, объём сообщения, единицы измерения.
 * Условия переписаны своими словами; каждый пример проверен запуском.
 */
val Task11Sheet = Cheatsheet(
    id = "task-11",
    title = "Задание 11. Количество информации",
    lead = "Мощность алфавита N и длина кода k дают объём сообщения I = k·i, где i = ceil(log2 N) — биты на символ. Часто ищут минимальную мощность алфавита или длину кода при ограничении на память.",
    basicCode = """
        from math import *

        i = ceil(log2(N))
        I = k * i
        bayt = ceil(I / 8)
    """.trimIndent(),
    warning = "Округляйте вверх до целых бит и байт. Сравнение «более» строгое: >, а не ≥.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Теория: формулы",
            lead = "Короткая памятка по расчёту объёма информации.",
            rows = listOf(
                TaskCodeRow("Мощность алфавита", "N = 2 ** i", "N символов"),
                TaskCodeRow("Биты на символ", "i = ceil(log2(N))", "i бит"),
                TaskCodeRow("Объём сообщения", "I = k * i", "I бит"),
                TaskCodeRow("Байты", "bayt = ceil(I / 8)", "bayt байт"),
                TaskCodeRow("Кбайты", "kbayt = ceil(bayt / 1024)", "kbayt Кбайт"),
                TaskCodeRow("Сравнение", "k * bayt > M * 1024", "более M Кбайт"),
                TaskCodeRow("Обратная задача", "N = 2 ** i", "по i находят N"),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Единицы измерения информации",
            lead = "Соотношения между единицами.",
            rows = listOf(
                TaskCodeRow("1 байт", "= 8 бит", "2³ бит"),
                TaskCodeRow("1 Кбайт", "= 1024 байта", "2¹⁰ байт = 2¹³ бит"),
                TaskCodeRow("1 Мбайт", "= 1024 Кбайта", "2²⁰ байт = 2²³ бит"),
                TaskCodeRow("1 Гбайт", "= 1024 Мбайта", "2³⁰ байт = 2³³ бит"),
                TaskCodeRow("1 Тбайт", "= 1024 Гбайта", "2⁴⁰ байт = 2⁴³ бит"),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Пример 1: минимальная мощность алфавита",
            lead = "Условие: серийный номер из 377 символов, всего 23155 номеров; на хранение нужно более 5536 Кбайт. Найдите минимальную мощность алфавита.",
            examples = listOf(
                CodeExample(
                    caption = "Перебор мощности алфавита",
                    code = """
                        from math import *

                        for n in range(2, 1000):
                            i = ceil(log2(n))
                            ser = ceil(377 * i / 8)
                            if 23155 * ser > 5536 * 1024:
                                print(n)
                                break
                    """.trimIndent(),
                    result = "33",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Пример 2: минимальная длина идентификатора",
            lead = "Условие: алфавит из 10 цифр, 26 латинских букв и 496 специальных символов; 725 идентификаторов занимают более 353 Кбайт. Найдите минимальную длину идентификатора.",
            examples = listOf(
                CodeExample(
                    caption = "Перебор длины идентификатора",
                    code = """
                        from math import *

                        n = 10 + 26 + 496
                        i = ceil(log2(n))
                        for l in range(1, 1000):
                            idb = ceil(l * i / 8)
                            if 725 * idb > 353 * 1024:
                                print(l)
                                break
                    """.trimIndent(),
                    result = "399",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Пример 3: минимальная длина пароля",
            lead = "Условие: пароль состоит из 10 цифр, 26 строчных и 26 прописных латинских букв; 1000 паролей занимают более 10 Кбайт. Найдите минимальную длину пароля.",
            examples = listOf(
                CodeExample(
                    caption = "Перебор длины пароля",
                    code = """
                        from math import *

                        n = 10 + 26 + 26
                        i = ceil(log2(n))
                        for l in range(1, 100):
                            b = ceil(l * i / 8)
                            if 1000 * b > 10 * 1024:
                                print(l)
                                break
                    """.trimIndent(),
                    result = "14",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Важные моменты",
            lead = "• i = ceil(log2(N)) — биты на один символ.\n• Объём сообщения I = k·i, где k — число символов.\n• 1 байт = 8 бит, 1 Кбайт = 1024 байта.\n• Округление всегда вверх: ceil, а не round.\n• Сравнение «более» — строгое: >, поэтому первое подходящее значение и есть ответ.",
        ),
    ),
)
