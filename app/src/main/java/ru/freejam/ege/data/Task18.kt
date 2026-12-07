package ru.freejam.ege.data

/**
 * Task 18 (Robot collecting coins on an N x N grid) — shown in the Tasks tab.
 * Structure follows the usual "theory → examples" layout. Wording and code are our own;
 * every snippet was executed, and the totals were cross-checked with the published answers.
 */
val Task18Sheet = Cheatsheet(
    id = "task-18",
    title = "Задание 18. Робот-сборщик монет",
    lead = "Квадрат разлинован на N × N клеток. Робот стартует в левой верхней клетке и идёт в правую нижнюю, за один ход перемещаясь вправо или вниз. В каждой клетке лежит монета достоинством от 1 до 100; посетив клетку, Робот забирает монету. Нужно найти максимальную и минимальную суммы, которые он может собрать.",
    basicCode = """
        a = [[1, 8, 8, 4],
             [10, 1, 1, 3],
             [1, 3, 12, 2],
             [2, 3, 5, 6]]
        dp = [[0] * len(a[0]) for _ in a]
        for i in range(len(a)):
            for j in range(len(a[0])):
                if i == 0 and j == 0:
                    dp[i][j] = a[i][j]           # начальная клетка
                    continue
                dp[i][j] = a[i][j] + max(        # или min() — для минимума
                    dp[i - 1][j] if i > 0 else -10**9,
                    dp[i][j - 1] if j > 0 else -10**9)
        print(dp[-1][-1])
    """.trimIndent(),
    warning = "Сумму для клетки считайте только по уже посчитанным соседям — сверху и слева. В начальной клетке dp равно самой монете, иначе теряется первый шаг; ответ стоит в правом нижнем углу.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Идея динамического программирования",
            lead = "Идём по клеткам слева направо и сверху вниз: к каждой клетке можно прийти только из верхней или из левой, поэтому сумма для клетки — это её монета плюс лучшая из двух соседних сумм.",
            examples = listOf(
                CodeExample(
                    caption = "Максимальная сумма",
                    code = """
                        a = [[1, 8, 8, 4],
                             [10, 1, 1, 3],
                             [1, 3, 12, 2],
                             [2, 3, 5, 6]]
                        n, m = len(a), len(a[0])
                        dp = [[0] * m for _ in range(n)]
                        for i in range(n):
                            for j in range(m):
                                if i == 0 and j == 0:
                                    dp[i][j] = a[i][j]
                                    continue
                                up = dp[i - 1][j] if i > 0 else -10**9
                                left = dp[i][j - 1] if j > 0 else -10**9
                                dp[i][j] = a[i][j] + max(up, left)
                        print(dp[n - 1][m - 1])
                    """.trimIndent(),
                    result = "41",
                ),
                CodeExample(
                    caption = "Минимальная сумма",
                    code = """
                        a = [[1, 8, 8, 4],
                             [10, 1, 1, 3],
                             [1, 3, 12, 2],
                             [2, 3, 5, 6]]
                        n, m = len(a), len(a[0])
                        dp = [[0] * m for _ in range(n)]
                        for i in range(n):
                            for j in range(m):
                                if i == 0 and j == 0:
                                    dp[i][j] = a[i][j]
                                    continue
                                up = dp[i - 1][j] if i > 0 else 10**9
                                left = dp[i][j - 1] if j > 0 else 10**9
                                dp[i][j] = a[i][j] + min(up, left)
                        print(dp[n - 1][m - 1])
                    """.trimIndent(),
                    result = "22",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Таблица промежуточных значений",
            lead = "Полезно распечатать всю таблицу dp: по ней видно, какая клетка дала ответ и где маршрут свернул не туда.",
            examples = listOf(
                CodeExample(
                    caption = "Заполнение по строкам и столбцам",
                    code = """
                        a = [[1, 8, 8, 4],
                             [10, 1, 1, 3],
                             [1, 3, 12, 2],
                             [2, 3, 5, 6]]
                        n, m = len(a), len(a[0])
                        dp = [[0] * m for _ in range(n)]
                        for i in range(n):
                            for j in range(m):
                                if i == 0 and j == 0:
                                    dp[i][j] = a[i][j]
                                    continue
                                up = dp[i - 1][j] if i > 0 else -10**9
                                left = dp[i][j - 1] if j > 0 else -10**9
                                dp[i][j] = a[i][j] + max(up, left)
                        for x in dp:
                            print(' '.join(map(str, x)))
                    """.trimIndent(),
                    result = "1 9 17 21\n11 12 18 24\n12 15 30 32\n14 18 35 41",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Прямоугольное поле и другие направления",
            lead = "Поле бывает прямоугольным, а маршрут — из левой нижней клетки в правую верхнюю: ходы те же (вправо и вверх), но строки перебираются снизу вверх, и «соседи» — нижняя и левая клетки.",
            examples = listOf(
                CodeExample(
                    caption = "Из левой нижней в правую верхнюю",
                    code = """
                        a = [[5, 2, 9, 1],
                             [3, 7, 4, 8],
                             [6, 1, 5, 2]]
                        n, m = len(a), len(a[0])
                        dp = [[0] * m for _ in range(n)]
                        for i in range(n - 1, -1, -1):
                            for j in range(m):
                                if i == n - 1 and j == 0:
                                    dp[i][j] = a[i][j]
                                    continue
                                down = dp[i + 1][j] if i < n - 1 else -10**9
                                left = dp[i][j - 1] if j > 0 else -10**9
                                dp[i][j] = a[i][j] + max(down, left)
                        print(dp[0][m - 1])
                    """.trimIndent(),
                    result = "30",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Обязательная клетка (заправка)",
            lead = "Если Робот обязан побывать в заданной клетке, маршрут делится на два: до этой клетки и от неё до конца. Обе таблицы строятся одним и тем же проходом, а монету обязательной клетки считаем один раз.",
            examples = listOf(
                CodeExample(
                    caption = "Маршрут через клетку (2, 1)",
                    code = """
                        a = [[1, 8, 8, 4],
                             [10, 1, 1, 3],
                             [1, 3, 12, 2],
                             [2, 3, 5, 6]]
                        n, m = len(a), len(a[0])
                        si, sj = 2, 1                     # обязательная клетка
                        def fill(si, sj):
                            dp = [[-10**9] * m for _ in range(n)]
                            dp[si][sj] = a[si][sj]
                            for i in range(si, n):
                                for j in range(sj, m):
                                    if i == si and j == sj:
                                        continue
                                    up = dp[i - 1][j] if i > si else -10**9
                                    left = dp[i][j - 1] if j > sj else -10**9
                                    dp[i][j] = a[i][j] + max(up, left)
                            return dp
                        d1 = fill(0, 0)                   # путь до клетки
                        d2 = fill(si, sj)                 # путь от клетки до конца
                        print(d1[si][sj] + d2[n - 1][m - 1] - a[si][sj])
                    """.trimIndent(),
                    result = "38",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Внутренние стены",
            lead = "Между соседними клетками могут стоять стены: ход через стену запрещён, поэтому у клетки остаётся один сосед или ни одного. Порядок обхода не меняется, но переход через закрытую стену пропускаем, а недостижимую клетку оставляем пустой. В примере стена задана парой координат двух соседних клеток.",
            examples = listOf(
                CodeExample(
                    caption = "Максимум при двух стенах",
                    code = """
                        a = [[1, 2, 3],
                             [4, 5, 6],
                             [7, 8, 9]]
                        wall = {('0,1', '0,2'), ('1,1', '2,1')}    # стены между клетками
                        n, m = len(a), len(a[0])
                        dp = [[None] * m for _ in range(n)]
                        dp[0][0] = a[0][0]
                        for i in range(n):
                            for j in range(m):
                                if i == 0 and j == 0:
                                    continue
                                vals = []
                                for pi, pj in ((i - 1, j), (i, j - 1)):
                                    if pi < 0 or pj < 0 or dp[pi][pj] is None:
                                        continue
                                    e = (f'{pi},{pj}', f'{i},{j}')
                                    if e in wall or e[::-1] in wall:
                                        continue
                                    vals.append(dp[pi][pj])
                                if vals:
                                    dp[i][j] = max(vals) + a[i][j]
                        print(dp[n - 1][m - 1])
                    """.trimIndent(),
                    result = "29",
                ),
                CodeExample(
                    caption = "Минимум при тех же стенах",
                    code = """
                        a = [[1, 2, 3],
                             [4, 5, 6],
                             [7, 8, 9]]
                        wall = {('0,1', '0,2'), ('1,1', '2,1')}
                        n, m = len(a), len(a[0])
                        dp = [[None] * m for _ in range(n)]
                        dp[0][0] = a[0][0]
                        for i in range(n):
                            for j in range(m):
                                if i == 0 and j == 0:
                                    continue
                                vals = []
                                for pi, pj in ((i - 1, j), (i, j - 1)):
                                    if pi < 0 or pj < 0 or dp[pi][pj] is None:
                                        continue
                                    e = (f'{pi},{pj}', f'{i},{j}')
                                    if e in wall or e[::-1] in wall:
                                        continue
                                    vals.append(dp[pi][pj])
                                if vals:
                                    dp[i][j] = min(vals) + a[i][j]
                        print(dp[n - 1][m - 1])
                    """.trimIndent(),
                    result = "23",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Важные моменты",
            lead = "• Робот ходит только вправо и вниз, поэтому динамика идёт в один проход — без рекурсии и перебора маршрутов.\n• Для максимума запрет на выход за поле задают очень малым числом (−10**9), для минимума — очень большим (10**9).\n• Сумма в клетке включает её собственную монету; в начальной клетке dp равно монете.\n• При внутренних стенах недостижимая клетка остаётся None, и её нельзя использовать как соседа.\n• Ответ — значение в правом нижнем углу; для минимума это min, для максимума max по тем же двум соседям.",
        ),
    ),
)
