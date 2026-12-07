package ru.freejam.ege.data

/**
 * Task 20 (game theory, one pile) — recursive template with memoization, brute force and printing.
 * Conditions are paraphrased; every snippet was run and its answers match the course notes
 * (Петя wins by the second move at S = 16 and 18; source tasks give 4/11 and 34/101).
 */
val Task20Sheet = Cheatsheet(
    id = "task-20",
    title = "Задание 20. Теория игр",
    lead = "Теория игр ищет S, при котором игрок выигрывает вторым ходом. Рекурсивный шаблон с мемоизацией, перебор и печать ответа.",
    basicCode = """
        from functools import lru_cache

        def moves(s):
            return s + 1, s + 3, s * 2

        @lru_cache(None)
        def f(s, m):
            if m == 0:
                return False
            if any(x >= 40 for x in moves(s)):
                return True
            return any(all(y < 40 and f(y, m - 1) for y in moves(x))
                       for x in moves(s) if x < 40)
    """.trimIndent(),
    warning = "Функция должна быть самодостаточной: определение moves и f дублируйте в каждом блоке. Мемоизацию включайте через lru_cache — без неё перебор повторно считает те же позиции.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Теория: одна куча",
            lead = "Игра: в куче S камней, 1 ≤ S ≤ 39. За один ход можно добавить 1 камень, добавить 3 камня или удвоить кучу. Игра кончается, когда камней становится не меньше 40; выиграл сделавший последний ход. Какаха — точка, из которой любой ход ведёт к победе соперника. Победная точка — точка, из которой можно подкинуть какаху.",
            examples = listOf(
                CodeExample(
                    caption = "Ходы из начальной позиции",
                    code = """
                        def moves(s):
                            return s + 1, s + 3, s * 2

                        print(*moves(18))
                        print(*moves(21))
                    """.trimIndent(),
                    result = "19 21 36\n22 24 42",
                ),
                CodeExample(
                    caption = "Кто выигрывает первым ходом",
                    code = """
                        END = 40

                        def moves(s):
                            return s + 1, s + 3, s * 2

                        for s in (18, 21):
                            print(s, any(x >= END for x in moves(s)))
                    """.trimIndent(),
                    result = "18 False\n21 True",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Рекурсивный шаблон с мемоизацией",
            lead = "Функция f(s, m) отвечает, может ли игрок, чей сейчас ход, выиграть, сделав не более m своих ходов. Если ход сразу доводит до 40 — победа. Иначе перебираем ходы в позицию, из которой соперник не выигрывает, а мы успеваем за m − 1 ходов. lru_cache хранит уже посчитанные пары (s, m).",
            examples = listOf(
                CodeExample(
                    caption = "Собираем все S с победой вторым ходом",
                    code = """
                        from functools import lru_cache

                        END = 40

                        def moves(s):
                            return s + 1, s + 3, s * 2

                        def can_end(s):
                            return any(x >= END for x in moves(s))

                        @lru_cache(None)
                        def f(s, m):
                            if m == 0:
                                return False
                            if can_end(s):
                                return True
                            for x in moves(s):
                                if x >= END:
                                    continue
                                if all(y < END and f(y, m - 1) for y in moves(x)):
                                    return True
                            return False

                        good = [s for s in range(1, 40) if not can_end(s) and f(s, 2)]
                        print(good)
                        print(min(good), max(good))
                    """.trimIndent(),
                    result = "[16, 18]\n16 18",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Перебор и печать ответа",
            lead = "Перебираем S по возрастанию и печатаем те, где Петя не выигрывает первым ходом, но выигрывает вторым. Если Петя не может выиграть вторым ходом, выигрышная стратегия достаётся второму игроку — Ване. Для проверки печатаем и отдельные S, включая неподходящее 17.",
            examples = listOf(
                CodeExample(
                    caption = "Печать по каждому S",
                    code = """
                        from functools import lru_cache

                        END = 40

                        def moves(s):
                            return s + 1, s + 3, s * 2

                        def can_end(s):
                            return any(x >= END for x in moves(s))

                        @lru_cache(None)
                        def f(s, m):
                            if m == 0:
                                return False
                            if can_end(s):
                                return True
                            for x in moves(s):
                                if x >= END:
                                    continue
                                if all(y < END and f(y, m - 1) for y in moves(x)):
                                    return True
                            return False

                        for s in (16, 17, 18):
                            print(s, 'Петя вторым ходом:', not can_end(s) and f(s, 2))
                    """.trimIndent(),
                    result = "16 Петя вторым ходом: True\n17 Петя вторым ходом: False\n18 Петя вторым ходом: True",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Пример из источника: +2, +3, ×3",
            lead = "Условие: в куче S камней, 1 ≤ S ≤ 40. Ход: добавить 2, добавить 3 или умножить на 3. Игра кончается при 41 камне и больше. Найдите минимальное и максимальное S, при которых Петя не выигрывает первым ходом, но выигрывает вторым.",
            examples = listOf(
                CodeExample(
                    caption = "Перебор S и ответ",
                    code = """
                        from functools import lru_cache

                        END = 41

                        def moves(s):
                            return s + 2, s + 3, s * 3

                        def can_end(s):
                            return any(x >= END for x in moves(s))

                        @lru_cache(None)
                        def f(s, m):
                            if m == 0:
                                return False
                            if can_end(s):
                                return True
                            for x in moves(s):
                                if x >= END:
                                    continue
                                if all(y < END and f(y, m - 1) for y in moves(x)):
                                    return True
                            return False

                        good = [s for s in range(1, 41) if not can_end(s) and f(s, 2)]
                        print(good)
                        print(min(good), max(good))
                    """.trimIndent(),
                    result = "[4, 9, 10, 11]\n4 11",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Пример из источника: −1, −5, ÷3",
            lead = "Условие: в куче S камней, S ≥ 11. Ход: убрать 1 камень, убрать 5 камней или уменьшить количество втрое с округлением вниз. Игра кончается при 10 камнях и меньше. Найдите минимальное и максимальное S для победы Пети вторым ходом.",
            examples = listOf(
                CodeExample(
                    caption = "Перебор убывающей игры",
                    code = """
                        from functools import lru_cache

                        def moves(s):
                            return s - 1, s - 5, s // 3

                        def can_end(s):
                            return any(x <= 10 for x in moves(s))

                        @lru_cache(None)
                        def f(s, m):
                            if m == 0:
                                return False
                            if can_end(s):
                                return True
                            for x in moves(s):
                                if x <= 10:
                                    continue
                                if all(y > 10 and f(y, m - 1) for y in moves(x)):
                                    return True
                            return False

                        good = [s for s in range(11, 121) if not can_end(s) and f(s, 2)]
                        print(good)
                        print(min(good), max(good))
                    """.trimIndent(),
                    result = "[34, 38, 99, 100, 101]\n34 101",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Важные моменты",
            lead = "• Каждый блок самодостаточен: moves и f определяйте внутри блока заново.\n• lru_cache(None) — мемоизация; без неё перебор повторно считает те же позиции.\n• Для убывающей игры меняйте условие конца и проверку хода: ≤ 10 вместо ≥ 40.\n• Ответ — минимум и максимум по всем S, где Петя выигрывает вторым ходом.\n• Петя не должен выигрывать первым ходом: это отдельная проверка not can_end(s).",
        ),
    ),
)
