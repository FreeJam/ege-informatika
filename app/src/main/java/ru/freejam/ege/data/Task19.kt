package ru.freejam.ege.data

/**
 * Task 19 (game theory) — positions where the first player wins with his very first move.
 * Conditions are paraphrased; every snippet was executed and its printed output matches the official
 * answers (27 значений S от 14 до 40; 12 и 13 — где выигрывает второй игрок).
 */
val Task19Sheet = Cheatsheet(
    id = "task-19",
    title = "Задание 19. Теория игр: выигрыш первым ходом",
    lead = "Игра с кучей камней: за ход её меняют по правилу задачи, а партия кончается, как только куча дошла до порога. Петя ходит первым, Ваня — вторым. В №19 спрашивают про позиции, где Петя выигрывает своим первым ходом: сколько их, какое минимальное S и какие два S отдают победу Ване.",
    basicCode = """
        from functools import lru_cache

        LIMIT = 41                          # порог: кучу довели — партия кончилась

        def moves(s):                       # ходы строго по условию задачи
            return [s + 2, s + 3, s * 3]

        @lru_cache(None)
        def petya(s, m):
            # m — сколько полуходов осталось; нечётное m — ходит Петя
            if s >= LIMIT:
                return m % 2 == 0           # порог пройден предыдущим ходом
            if m == 0:
                return False                # ходы кончились, победы нет
            h = [petya(ns, m - 1) for ns in moves(s)]
            return any(h) if m % 2 == 1 else all(h)
    """.trimIndent(),
    warning = "Позиция s не меньше LIMIT — это уже конец партии: туда кучу привёл соперник, поэтому ходящий сейчас проиграл. В шаблоне за это отвечает return m % 2 == 0; если вернуть True, победа достанется не тому игроку.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Что спрашивают в №19",
            lead = "Выигрыш первым ходом — это когда Петя одним ходом доводит кучу до порога, и Ване уже нечем ответить. Перебор S по возрастанию даёт сразу и количество таких позиций, и их границы.",
            examples = listOf(
                CodeExample(
                    caption = "Порог 41, ходы +2, +3 и ×3, S от 1 до 40",
                    code = """
                        LIMIT = 41

                        def moves(s):
                            return [s + 2, s + 3, s * 3]

                        def petya1(s):
                            return any(ns >= LIMIT for ns in moves(s))

                        win = [s for s in range(1, 41) if petya1(s)]
                        print(len(win))
                        print(min(win), max(win))
                    """.trimIndent(),
                    result = "27\n14 40",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Шаблон: рекурсивная функция с мемоизацией",
            lead = "petya(s, m) отвечает на вопрос «побеждает ли Петя, если до конца партии осталось m полуходов». Полуход — один ход любого игрока: нечётное m — очередь Пети, чётное — Вани. Петя перебирает свои ходы через any (ему хватает одного удачного), Ваня — через all (Петя обязан выдержать все ответы).",
            examples = listOf(
                CodeExample(
                    caption = "Проверка на четырёх позициях: m = 1 — свой первый ход, m = 3 — свой второй",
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

                        for s in [12, 13, 14, 20]:
                            print(s, petya(s, 1), petya(s, 3))
                    """.trimIndent(),
                    result = "12 False False\n13 False False\n14 True True\n20 True True",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Перебор S и печать ответа",
            lead = "Список собирают включением условия в генератор: [s for s in range(...) if petya(s, m)]. len() даёт количество, min() и max() — границы. Второй вопрос №19 — два S, где Петя не бьёт первым ходом, зато Ваня бьёт своим первым при любом ходе Пети.",
            examples = listOf(
                CodeExample(
                    caption = "Ответы 19а и 19б одной программой",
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

                        def vanya1(s):
                            return not petya(s, 1) and all(any(n2 >= LIMIT for n2 in moves(n1)) for n1 in moves(s))

                        first = [s for s in range(1, 41) if petya(s, 1)]
                        print(len(first), min(first), max(first))
                        print([s for s in range(1, 41) if vanya1(s)])
                    """.trimIndent(),
                    result = "27 14 40\n[12, 13]",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Пример с маленькими числами",
            lead = "Условие: в куче от 1 до 39 камней, за ход можно добавить 1 или 3 камня либо удвоить кучу, партия заканчивается, когда камней стало 40 или больше.",
            examples = listOf(
                CodeExample(
                    caption = "Ходы +1, +3, ×2 и порог 40: Петя бьёт с 20, а при S = 19 первым бьёт Ваня",
                    code = """
                        from functools import lru_cache

                        LIMIT = 40

                        def moves(s):
                            return [s + 1, s + 3, s * 2]

                        @lru_cache(None)
                        def petya(s, m):
                            if s >= LIMIT:
                                return m % 2 == 0
                            if m == 0:
                                return False
                            h = [petya(ns, m - 1) for ns in moves(s)]
                            return any(h) if m % 2 == 1 else all(h)

                        win = [s for s in range(1, 40) if petya(s, 1)]
                        print(win[:4], len(win))
                        print(petya(19, 1))
                        print(all(any(n2 >= LIMIT for n2 in moves(n1)) for n1 in moves(19)))
                    """.trimIndent(),
                    result = "[20, 21, 22, 23] 20\nFalse\nTrue",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Таблица-памятка: что меняется между 19, 20 и 21",
            lead = "Шаблон один и тот же, меняются только число полуходов и вопрос задания. №19 — выигрыш Пети своим первым ходом, №20 — своим вторым при любом ходе Вани, №21 — выигрыш Вани, то есть проигрыш Пети.",
            examples = listOf(
                CodeExample(
                    caption = "№19 и №20 на тех же малых числах",
                    code = """
                        from functools import lru_cache

                        LIMIT = 40

                        def moves(s):
                            return [s + 1, s + 3, s * 2]

                        @lru_cache(None)
                        def petya(s, m):
                            if s >= LIMIT:
                                return m % 2 == 0
                            if m == 0:
                                return False
                            h = [petya(ns, m - 1) for ns in moves(s)]
                            return any(h) if m % 2 == 1 else all(h)

                        print(min(s for s in range(1, 40) if petya(s, 1)))
                        print([s for s in range(1, 40) if petya(s, 3) and not petya(s, 1)])
                    """.trimIndent(),
                    result = "20\n[16, 18]",
                ),
            ),
            rows = listOf(
                TaskCodeRow("№19: Петя", "petya(s, 1)", "выигрывает своим первым ходом"),
                TaskCodeRow("№20: Петя", "petya(s, 3) и не petya(s, 1)", "выигрывает своим вторым при любом ходе Вани"),
                TaskCodeRow("№21: Ваня", "vanya(s, 2) и не vanya(s, 1)", "первым или вторым, но не только первым"),
                TaskCodeRow("Нечётное m", "any(h)", "ходит Петя: хватает одного хорошего хода"),
                TaskCodeRow("Чётное m", "all(h)", "ходит Ваня: Петя должен выдержать все ответы"),
                TaskCodeRow("Порог", "s >= LIMIT", "партия кончилась, ходящий проиграл"),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Важные моменты",
            lead = "• Границу выигрыша задаёт порог: партия обязана закончиться, как только куча стала не меньше LIMIT.\n• Кто ходит: Петя первым, Ваня вторым; ходы берут строго из условия — +1, +3 и ×2 это три разных полухода.\n• Нечётное m — очередь Пети, чётное — Вани; перепутать чётность значит отдать победу не тому.\n• №19 — только первый ход Пети; «два S» в условии означают, что ответ ищут перебором.\n• Мемоизация через lru_cache обязательна: без неё дерево перебора растёт втрое на каждом полуходе.\n• Ответ печатают по возрастанию S: минимальное подходящее — первое в списке.",
        ),
    ),
)