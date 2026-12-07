package ru.freejam.ege.data

/**
 * Task 26 (Excel / data processing) — two templates: Excel logic in words and a Python template.
 * Conditions are paraphrased; every runnable snippet was executed and its results match the course notes
 * (26_3.txt → 3867 66; sample list 80/30/50/40 with S = 100 → 2 50).
 */
val Task26Sheet = Cheatsheet(
    id = "task-26",
    title = "Задание 26. Обработка данных в Excel",
    lead = "Задача про архив: есть свободное место S и N файлов. Нужно взять максимум файлов, а среди наборов максимального числа — наибольший возможный файл.",
    basicCode = """
        f = open("26.txt")
        s, n = map(int, f.readline().split())
        a = [int(f.readline()) for _ in range(n)]
        f.close()
        a.sort()
        total = 0
        k = 0
        for x in a:
            if total + x > s:
                break
            total += x
            k += 1
        rest = s - total
        best = a[k - 1]
        for x in a[k:]:
            if x <= a[k - 1] + rest:
                best = x
        print(k, best)
    """.trimIndent(),
    warning = "Файл должен лежать в папке запуска. Первая строка — S и N; далее N строк по одному числу. Сортировка по возрастанию, набор — первые k наименьших.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Excel-логика словами",
            lead = "Те же шаги, что и в коде: открыть текстовый файл, разбить по столбцам, отсортировать по возрастанию, накопить сумму и остановиться перед переполнением. Диапазон — все N чисел без заголовка; СУММ, МАКС, СЧЁТ, СУММЕСЛИ и ЕСЛИ дают те же ответы.",
            rows = listOf(
                TaskCodeRow("Открыть файл в Excel", "Данные → Из текста → Текст по столбцам", "значения в столбце A"),
                TaskCodeRow("Сортировка", "Данные → Сортировка → Столбец A → по возрастанию", "наименьшие сверху"),
                TaskCodeRow("Диапазон", "A2:A10001", "все N значений без заголовка"),
                TaskCodeRow("Сумма", "=СУММ(A2:A10001)", "сумма чисел диапазона"),
                TaskCodeRow("Максимум", "=МАКС(A2:A10001)", "наибольшее число"),
                TaskCodeRow("Количество чисел", "=СЧЁТ(A2:A10001)", "сколько чисел в диапазоне"),
                TaskCodeRow("Сумма по условию", "=СУММЕСЛИ(A2:A10001;\">0\")", "сумма по критерию"),
                TaskCodeRow("Условие", "=ЕСЛИ(A2>0;A2;0)", "значение или 0 по условию"),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Python-шаблон: компактный проверяемый пример",
            lead = "Проверяемый пример со списком внутри кода: S = 100, файлы 80, 30, 50, 40. Сортируем: 30, 40, 50, 80. Берём 30 (сумма 30) и 40 (сумма 70), следующий 50 не влезает. Остаток места 30; вместо 40 можно положить 50, потому что 40 + 30 = 70 ≥ 50. Ответ: 2 50.",
            examples = listOf(
                CodeExample(
                    caption = "Сортировка и набор",
                    code = """
                        data = [80, 30, 50, 40]
                        s = 100

                        data.sort()
                        total = 0
                        k = 0
                        for x in data:
                            if total + x > s:
                                break
                            total += x
                            k += 1
                        rest = s - total
                        best = data[k - 1]
                        for x in data[k:]:
                            if x <= data[k - 1] + rest:
                                best = x
                        print(k, best)
                    """.trimIndent(),
                    result = "2 50",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Проверяемый пример с другим набором",
            lead = "Тот же шаблон на других числах: S = 50, файлы 10, 20, 30. Берём 10 и 20 (сумма 30), 30 не влезает. Остаток 20; наибольший подходящий файл из оставшихся — 30, потому что 20 + 20 = 40 ≥ 30. Ответ: 2 30.",
            examples = listOf(
                CodeExample(
                    caption = "Другой набор",
                    code = """
                        data = [10, 20, 30]
                        s = 50

                        data.sort()
                        total = 0
                        k = 0
                        for x in data:
                            if total + x > s:
                                break
                            total += x
                            k += 1
                        rest = s - total
                        best = data[k - 1]
                        for x in data[k:]:
                            if x <= data[k - 1] + rest:
                                best = x
                        print(k, best)
                    """.trimIndent(),
                    result = "2 30",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Пример из источника: файл 26_3.txt",
            lead = "Тот же разбор на файле из условия: в первой строке 77550 и 10000, далее 10000 объёмов. Ответ, полученный программой, совпадает с ответом курса.",
            examples = listOf(
                CodeExample(
                    caption = "Чтение файла и ответ",
                    code = """
                        f = open("26_3.txt")
                        s, n = map(int, f.readline().split())
                        a = [int(f.readline()) for _ in range(n)]
                        f.close()
                        a.sort()
                        total = 0
                        k = 0
                        for x in a:
                            if total + x > s:
                                break
                            total += x
                            k += 1
                        rest = s - total
                        best = a[k - 1]
                        for x in a[k:]:
                            if x <= a[k - 1] + rest:
                                best = x
                        print(k, best)
                    """.trimIndent(),
                    result = "при файле из условия: 3867 66",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Шаблон с файлом",
            lead = "Шаблон читает файл 26.txt из папки запуска: первая строка — S и N, далее N строк с объёмами. Печатает два числа через пробел. Подставьте свой файл — и получите ответ задания.",
            examples = listOf(
                CodeExample(
                    caption = "Шаблон чтения файла",
                    code = """
                        f = open("26.txt")
                        s, n = map(int, f.readline().split())
                        a = [int(f.readline()) for _ in range(n)]
                        f.close()
                        a.sort()
                        total = 0
                        k = 0
                        for x in a:
                            if total + x > s:
                                break
                            total += x
                            k += 1
                        rest = s - total
                        best = a[k - 1]
                        for x in a[k:]:
                            if x <= a[k - 1] + rest:
                                best = x
                        print(k, best)
                    """.trimIndent(),
                    result = "при файле из условия: 3867 66",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Важные моменты",
            lead = "• Сортировка по возрастанию — набор из первых k наименьших файлов.\n• Первый ответ — число k.\n• Второй ответ — максимум из a[k − 1] + остаток места и подходящего файла из a[k:].\n• Файл читается в папке запуска; N строк — по одному числу.\n• В Excel те же шаги: сортировка, накопленная сумма, МАКС.\n• Для кузова (26.2) логика та же, меняется только формулировка.",
        ),
    ),
)
