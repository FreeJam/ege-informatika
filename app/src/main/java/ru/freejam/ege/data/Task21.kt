package ru.freejam.ege.data

/**
 * Task 21 (game theory) — the second player wins with his first or second move.
 * Conditions are paraphrased; every snippet was executed and its printed output matches the official
 * answers (мины 12 и 13; минимальное S = 7 для задачи 2023 года).
 */
val Task21Sheet = Cheatsheet(
    id = "task-21",
    title = "Задание 21. Теория игр: выигрыш вторым ходом",
    lead = "В №21 побеждает второй игрок — Ваня. Позицию, из которой ходящий при любой игре проигрывает, называют миной, а позицию, где он выигрывает сразу, — победной точкой. Условие требует, чтобы Ваня успевал выиграть первым или вторым ходом, но не умел гарантированно выиграть только первым.",
    basicCode = """
        from functools import lru_cache

        LIMIT = 41

        def moves(s):                       # ходы строго по условию задачи
            return [s + 2, s + 3, s * 3]

        @lru_cache(None)
        def hit(s):                         # можно добить кучу одним ходом
            return any(ns >= LIMIT for ns in moves(s))

        @lru_cache(None)
        def vanya(s, k):                    # ход Пети, у Вани осталось k своих ходов
            if hit(s) or k == 0:
                return False
            return all(step(ns, k) for ns in moves(s))

        @lru_cache(None)
        def step(s, k):                     # ход Вани
            if hit(s):
                return True                 # бьёт сразу
            if k == 1:
                return False
            return any(vanya(ns, k - 1) for ns in moves(s))
    """.trimIndent(),
    warning = "Ваня выигрывает не тогда, когда бьёт сам, а когда его ход отдаёт Пете мину: у Пети нет выигрышного хода, и любой его ход приводит к немедленной победе Вани. «Ваня бьёт сразу» и «Ваня выигрывает вторым ходом» — разные условия, в шаблоне это k = 1 и k = 2.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Что спрашивают в №21",
            lead = "Формулировка задания 21: найдите минимальное S, при котором у Вани есть выигрышная стратегия выиграть первым или вторым ходом при любой игре Пети, и при этом нет стратегии гарантированно выиграть только первым ходом. Первый шаг — найти мины: позиции, куда Ваня «подкидывает» Петю.",
            examples = listOf(
                CodeExample(
                    caption = "Мины при пороге 41 и ходах +2, +3 и ×3",
                    code = """
                        LIMIT = 41

                        def moves(s):
                            return [s + 2, s + 3, s * 3]

                        def mine(s):
                            return not any(ns >= LIMIT for ns in moves(s)) and all(
                                any(n2 >= LIMIT for n2 in moves(n1)) for n1 in moves(s))

                        print([s for s in range(1, 41) if mine(s)])
                    """.trimIndent(),
                    result = "[12, 13]",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Шаблон: две рекурсивные функции",
            lead = "vanya(s, k) — ход Пети, у Вани осталось k своих ходов. step(s, k) — ход Вани. Ваня перебирает свои ходы через any (ему хватает одного удачного), а его стратегия обязана выдержать все ходы Пети, поэтому в vanya стоит all. Мемоизация нужна обеим функциям.",
            examples = listOf(
                CodeExample(
                    caption = "k = 1 — Ваня бьёт сразу, k = 2 — своим вторым ходом",
                    code = """
                        from functools import lru_cache

                        LIMIT = 41

                        def moves(s):
                            return [s + 2, s + 3, s * 3]

                        @lru_cache(None)
                        def hit(s):
                            return any(ns >= LIMIT for ns in moves(s))

                        @lru_cache(None)
                        def vanya(s, k):
                            if hit(s) or k == 0:
                                return False
                            return all(step(ns, k) for ns in moves(s))

                        @lru_cache(None)
                        def step(s, k):
                            if hit(s):
                                return True
                            if k == 1:
                                return False
                            return any(vanya(ns, k - 1) for ns in moves(s))

                        for s in [7, 8, 12, 13]:
                            print(s, vanya(s, 1), vanya(s, 2))
                    """.trimIndent(),
                    result = "7 False True\n8 False True\n12 True True\n13 True True",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Перебор S и печать ответа",
            lead = "Ответ — пересечение трёх условий: Петя не бьёт первым ходом, Ваня успевает за два своих хода и при этом одним ходом не выигрывает. Перебор идёт по возрастанию, поэтому первое подходящее S и есть ответ.",
            examples = listOf(
                CodeExample(
                    caption = "Официальное задание 21 с порогом 41: минимум 7",
                    code = """
                        from functools import lru_cache

                        LIMIT = 41

                        def moves(s):
                            return [s + 2, s + 3, s * 3]

                        @lru_cache(None)
                        def petya(s, m):
                            if s >= LIMIT:
                                return m % 2 == 0
                            if m == 0:
                                return False
                            h = [petya(ns, m - 1) for ns in moves(s)]
                            return any(h) if m % 2 == 1 else all(h)

                        @lru_cache(None)
                        def hit(s):
                            return any(ns >= LIMIT for ns in moves(s))

                        @lru_cache(None)
                        def vanya(s, k):
                            if hit(s) or k == 0:
                                return False
                            return all(step(ns, k) for ns in moves(s))

                        @lru_cache(None)
                        def step(s, k):
                            if hit(s):
                                return True
                            if k == 1:
                                return False
                            return any(vanya(ns, k - 1) for ns in moves(s))

                        ans = [s for s in range(1, 41) if not petya(s, 1) and vanya(s, 2) and not vanya(s, 1)]
                        print(ans, 'минимум', min(ans))
                    """.trimIndent(),
                    result = "[7, 8] минимум 7",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Пример с маленькими числами",
            lead = "Условие: в куче от 1 до 39 камней, за ход можно добавить 1 или 3 камня либо удвоить кучу, партия заканчивается на 40 камнях. Вопрос: выигрывает ли Ваня при S = 15 и успевает ли он одним ходом.",
            examples = listOf(
                CodeExample(
                    caption = "Из 15 Петя не бьёт, но и Ваня одним ходом не бьёт — только вторым",
                    code = """
                        from functools import lru_cache

                        LIMIT = 40

                        def moves(s):
                            return [s + 1, s + 3, s * 2]

                        @lru_cache(None)
                        def hit(s):
                            return any(ns >= LIMIT for ns in moves(s))

                        @lru_cache(None)
                        def vanya(s, k):
                            if hit(s) or k == 0:
                                return False
                            return all(step(ns, k) for ns in moves(s))

                        @lru_cache(None)
                        def step(s, k):
                            if hit(s):
                                return True
                            if k == 1:
                                return False
                            return any(vanya(ns, k - 1) for ns in moves(s))

                        print(vanya(15, 1), vanya(15, 2))
                        print(vanya(15, 1) or vanya(15, 2))
                    """.trimIndent(),
                    result = "False True\nTrue",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Где Ваня ставит мину",
            lead = "Из позиции 7 у Пети три хода: 9, 10 и 21. В первом и втором случае ответ Вани ведёт в мину 12 или 13, а в третьем Ваня бьёт сам: 21 × 3 = 63, порог 41 пройден.",
            examples = listOf(
                CodeExample(
                    caption = "Три хода Пети из позиции 7 и ответ Вани на каждый",
                    code = """
                        LIMIT = 41

                        def moves(s):
                            return [s + 2, s + 3, s * 3]

                        def hit(s):
                            return any(ns >= LIMIT for ns in moves(s))

                        for p in moves(7):
                            print(p, hit(p), [v for v in moves(p) if v in (12, 13)])
                    """.trimIndent(),
                    result = "9 False [12]\n10 False [12, 13]\n21 True []",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Таблица-памятка: что меняется между 19, 20 и 21",
            lead = "Один шаблон, три вопроса. В №19 и №20 побеждает Петя, в №21 — Ваня, поэтому условия переворачиваются: то, что было выигрышем первого, становится проигрышем при проверке второго.",
            rows = listOf(
                TaskCodeRow("№19: Петя", "petya(s, 1)", "выигрывает своим первым ходом"),
                TaskCodeRow("№20: Петя", "petya(s, 3) и не petya(s, 1)", "выигрывает своим вторым при любом ходе Вани"),
                TaskCodeRow("№21: Ваня", "vanya(s, 2) и не vanya(s, 1)", "первым или вторым, но не только первым"),
                TaskCodeRow("Мина", "not hit(s) и все ответы Вани бьют", "ходящий проигрывает при любой игре"),
                TaskCodeRow("Победная точка", "hit(s)", "ходящий выигрывает сразу"),
                TaskCodeRow("Порог", "s >= LIMIT", "партия кончилась, ходящий проиграл"),
            ),
        ),
        SheetSection(
            number = 7,
            title = "Важные моменты",
            lead = "• Граница выигрыша — порог из условия: партия обязана закончиться, как только куча стала не меньше LIMIT.\n• Кто ходит: Петя первым, Ваня вторым; Ваня успевает своим первым или вторым ходом, то есть не позже 4-го полухода.\n• Условие «нет стратегии выиграть только первым» проверяют отдельно: not vanya(s, 1).\n• Мина — позиция проигравшего, победная точка — позиция того, кто бьёт сразу; их не путают при ответе.\n• Перебор только по возрастанию S: минимальное подходящее значение и есть ответ.\n• Ходы берут строго из условия: +2, +3 и ×3 — три разных варианта, а не «любое увеличение».",
        ),
    ),
)