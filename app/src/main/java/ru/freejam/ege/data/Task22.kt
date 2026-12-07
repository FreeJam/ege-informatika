package ru.freejam.ege.data

/**
 * Task 22 (analysis of parallel processes) — shown in the Tasks tab.
 * Structure follows the usual "theory → examples" layout. Wording and code are our own;
 * every snippet was executed, and the answers were cross-checked with the course answer list.
 */
val Task22Sheet = Cheatsheet(
    id = "task-22",
    title = "Задание 22. Анализ параллельных процессов",
    lead = "В файле — информация о N вычислительных процессах: идентификатор, время выполнения в миллисекундах и идентификаторы процессов, от которых он зависит. Процесс начинается только после завершения всех своих зависимостей, независимые друг от друга процессы могут идти параллельно. Нужно найти число одновременно выполняемых процессов в заданный момент либо полное время.",
    basicCode = """
        p = {1: (3, []), 2: (4, [1]), 3: (2, [2, 4])}   # ID: (время, зависимости)
        start, finish = {}, {}
        while len(finish) < len(p):
            for k, (t, deps) in p.items():
                if k in finish or not all(d in finish for d in deps):
                    continue
                start[k] = max((finish[d] for d in deps), default=0) + 1
                finish[k] = start[k] + t - 1
    """.trimIndent(),
    warning = "Процесс занимает миллисекунды с номера start по finish включительно, поэтому длительность 4 при start = 1 даёт finish = 4, а не 5. Номер «7-й мс» проверяйте нестрого: start <= 7 <= finish.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Как читать таблицу процессов",
            lead = "Три столбца: ID процесса, время его выполнения в миллисекундах и список ID процессов, от которых он зависит (разделитель «;»). Значение 0 в третьем столбце означает, что процесс ни от кого не зависит и может стартовать с первого же момента.",
            rows = listOf(
                TaskCodeRow("Столбец 1", "ID процесса", "номер процесса"),
                TaskCodeRow("Столбец 2", "t", "время выполнения, мс"),
                TaskCodeRow("Столбец 3", "deps", "ID зависимостей через «;»"),
                TaskCodeRow("Независимый процесс", "0", "зависимостей нет"),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Моменты начала и конца",
            lead = "Начало процесса — максимум из моментов завершения его зависимостей плюс один; независимый процесс начинается с 1. Конец — начало плюс время минус один. Считаем в цикле, пока не заполнены все процессы: так порядок вычислений подбирается сам, даже если ID в таблице перепутаны.",
            examples = listOf(
                CodeExample(
                    caption = "Таблица моментов",
                    code = """
                        p = {1: (3, []),
                             2: (4, [1]),
                             3: (2, [2, 4]),
                             4: (5, []),
                             5: (8, [1, 4]),
                             6: (3, [1])}
                        start, finish = {}, {}
                        while len(finish) < len(p):
                            for k, (t, deps) in p.items():
                                if k in finish:
                                    continue
                                if all(d in finish for d in deps):
                                    start[k] = max((finish[d] for d in deps), default=0) + 1
                                    finish[k] = start[k] + t - 1
                        for k in sorted(p):
                            print(k, start[k], finish[k])
                    """.trimIndent(),
                    result = "1 1 3\n2 4 7\n3 8 9\n4 1 5\n5 6 13\n6 4 6",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Сколько процессов идёт одновременно",
            lead = "Каждый процесс добавляет единицу в счётчик для всех миллисекунд своего интервала. Максимум этого счётчика и есть максимальное число параллельных процессов; если в задании назван конкретный момент, берут только его счётчик.",
            examples = listOf(
                CodeExample(
                    caption = "Счётчик по миллисекундам",
                    code = """
                        p = {1: (3, []),
                             2: (4, [1]),
                             3: (2, [2, 4]),
                             4: (5, []),
                             5: (8, [1, 4]),
                             6: (3, [1])}
                        start, finish = {}, {}
                        while len(finish) < len(p):
                            for k, (t, deps) in p.items():
                                if k in finish:
                                    continue
                                if all(d in finish for d in deps):
                                    start[k] = max((finish[d] for d in deps), default=0) + 1
                                    finish[k] = start[k] + t - 1
                        cnt = [0] * (max(finish.values()) + 2)
                        for k in p:
                            for t in range(start[k], finish[k] + 1):
                                cnt[t] += 1
                        for t in range(1, max(finish.values()) + 1):
                            print(t, cnt[t])
                    """.trimIndent(),
                    result = "1 2\n2 2\n3 2\n4 3\n5 3\n6 3\n7 2\n8 2\n9 2\n10 1\n11 1\n12 1\n13 1",
                ),
                CodeExample(
                    caption = "Процессы на 7-й миллисекунде",
                    code = """
                        p = {1: (3, []),
                             2: (4, [1]),
                             3: (2, [2, 4]),
                             4: (5, []),
                             5: (8, [1, 4]),
                             6: (3, [1])}
                        start, finish = {}, {}
                        while len(finish) < len(p):
                            for k, (t, deps) in p.items():
                                if k in finish:
                                    continue
                                if all(d in finish for d in deps):
                                    start[k] = max((finish[d] for d in deps), default=0) + 1
                                    finish[k] = start[k] + t - 1
                        print([k for k in sorted(p) if start[k] <= 7 <= finish[k]])
                        print(len([k for k in p if start[k] <= 7 <= finish[k]]))
                    """.trimIndent(),
                    result = "[2, 5]\n2",
                ),
                CodeExample(
                    caption = "Максимум и первый момент",
                    code = """
                        p = {1: (3, []),
                             2: (4, [1]),
                             3: (2, [2, 4]),
                             4: (5, []),
                             5: (8, [1, 4]),
                             6: (3, [1])}
                        start, finish = {}, {}
                        while len(finish) < len(p):
                            for k, (t, deps) in p.items():
                                if k in finish:
                                    continue
                                if all(d in finish for d in deps):
                                    start[k] = max((finish[d] for d in deps), default=0) + 1
                                    finish[k] = start[k] + t - 1
                        cnt = [0] * (max(finish.values()) + 2)
                        for k in p:
                            for t in range(start[k], finish[k] + 1):
                                cnt[t] += 1
                        best = max(cnt[1:])
                        print(best, cnt.index(best))
                    """.trimIndent(),
                    result = "3 4",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Полное время завершения",
            lead = "Когда все процессы стартуют в самое раннее допустимое время, работа всей совокупности заканчивается на последнем занятом моменте — это максимальный finish по всем процессам.",
            examples = listOf(
                CodeExample(
                    caption = "Время завершения всей совокупности",
                    code = """
                        p = {1: (3, []),
                             2: (4, [1]),
                             3: (2, [2, 4]),
                             4: (5, []),
                             5: (8, [1, 4]),
                             6: (3, [1])}
                        start, finish = {}, {}
                        while len(finish) < len(p):
                            for k, (t, deps) in p.items():
                                if k in finish:
                                    continue
                                if all(d in finish for d in deps):
                                    start[k] = max((finish[d] for d in deps), default=0) + 1
                                    finish[k] = start[k] + t - 1
                        print(max(finish.values()))
                    """.trimIndent(),
                    result = "13",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Важные моменты",
            lead = "• Моменты — целые: процесс длительностью t, начавшийся в s, занимает s … s + t − 1.\n• start = max(finish зависимостей) + 1; для независимого процесса start = 1.\n• Интервал включается с обоих концов, поэтому проверка момента — start <= m <= finish.\n• Порядок строк в таблице значения не имеет: расчёт в цикле сам ждёт готовности зависимостей.\n• Полное время — max(finish), а не сумма всех времён: параллельные процессы идут одновременно.\n• Если в задании просят именно «максимум одновременных», берите max по счётчику, а не счётчик в последний момент.",
        ),
    ),
)
