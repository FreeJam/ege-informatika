package ru.freejam.ege.data

/**
 * Task 15 (логика и множества) — шаблоны из бумажных подсказок.
 * Условия переписаны своими словами; каждый пример прогнан, вывод сверен с официальными ответами.
 * Субтемы: делимость, больше/меньше, отрезки на числовой прямой.
 */
val Task15Sheet = Cheatsheet(
    id = "task-15",
    title = "Задание 15. Логика и множества",
    lead = "Логическое выражение должно быть тождественно истинно при любых значениях переменных. Перебираем искомое A и проверяем all() — первый подходящий даёт ответ.",
    basicCode = """
        # проверка, что выражение истинно при всех x
        def f(x):
            return <логическое выражение через a>

        for a in range(..., -1):
            if all(f(x) for x in range(1, 1000)):
                print(a)
                break
    """.trimIndent(),
    warning = "Импликация A → B записывается в Python как A <= B, эквивалентность A ≡ B — как A == B. Не путайте логическое «следует» с арифметическим сравнением.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Теория: логические связки",
            lead = "Выражение строят из сравнений по правилам математической логики: ¬ — not, ∧ — and, ∨ — or, → — следование (A <= B), ≡ — равенство значений (A == B).",
            examples = listOf(
                CodeExample(
                    caption = "Таблица истинности импликации и эквивалентности",
                    code = """
                        for a in (0, 1):
                            for b in (0, 1):
                                print(a, b, int(a <= b), int(a == b))
                    """.trimIndent(),
                    result = "0 0 1 1\n0 1 1 0\n1 0 0 0\n1 1 1 1",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Шаблон: делимость",
            lead = "Условие: ДЕЛ(x, y) значит «x делится на y без остатка». Для какого наибольшего A выражение (¬ДЕЛ(x, 7) ∧ ДЕЛ(x, 13)) → (x > A − 40) истинно при любом натуральном x?",
            examples = listOf(
                CodeExample(
                    caption = "Перебор A по убыванию с проверкой all()",
                    code = """
                        def f(x):
                            return ((not (x % 7 == 0)) and (x % 13 == 0)) <= (x > (a - 40))

                        for a in range(1000, 0, -1):
                            if all(f(x) for x in range(1, 2000)):
                                print(a)
                                break
                    """.trimIndent(),
                    result = "52",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Шаблон: больше/меньше",
            lead = "Условие: для какого наименьшего натурального A формула (y > 10) ∨ (x·A > y + x) тождественно истинна при любых натуральных x и y?",
            examples = listOf(
                CodeExample(
                    caption = "Перебор A по возрастанию на двойном цикле",
                    code = """
                        def f(x, y):
                            return (y > 10) or ((x * a) > (y + x))

                        for a in range(1, 1001):
                            if all(f(x, y) for x in range(1, 1001) for y in range(1, 1001)):
                                print(a)
                                break
                    """.trimIndent(),
                    result = "12",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Шаблон: отрезки, наименьшая длина",
            lead = "Условие: на числовой прямой даны отрезки M = [32; 68] и N = [54; 76]. Укажите наименьшую возможную длину отрезка A, при которой ¬((x ∈ M) ∨ (x ∈ N)) ≡ ¬(x ∈ A) истинно при любом x.",
            examples = listOf(
                CodeExample(
                    caption = "Строим A с пустого списка, добавляя нарушителей",
                    code = """
                        m = list(range(32, 69))
                        n = list(range(54, 76))
                        a = []
                        for x in range(101):
                            if not ((not (x in m or x in n)) == (x not in a)):
                                a.append(x)
                        print(len(a))
                    """.trimIndent(),
                    result = "44",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Шаблон: отрезки, наибольшая длина",
            lead = "Условие: даны отрезки C = [48; 94] и J = [83; 100]. Укажите наибольшую возможную длину отрезка A, при которой ¬((x ∈ C) ∨ (x ∈ J)) → ¬(x ∈ A) истинно при любом x.",
            examples = listOf(
                CodeExample(
                    caption = "Берём полный список и вычёркиваем не лежащие в A",
                    code = """
                        c = list(range(48, 94))
                        j = list(range(83, 100))
                        a = list(range(200))
                        for x in range(200):
                            if not ((not (x in c or x in j)) <= (x not in a)):
                                a.remove(x)
                        print(len(a))
                    """.trimIndent(),
                    result = "52",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Важные моменты",
            lead = "• Импликация: A → B есть not A or B, в Python — A <= B.\n• Эквивалентность: A ≡ B — это A == B, а neg — not(...).\n• Для наибольшего A перебирайте по убыванию с break, для наименьшего — по возрастанию.\n• Отрезки задавайте list(range(начало, конец+1)); конец в range не включён.\n• Для наименьшей длины A начинайте с пустого списка и добавляйте x-нарушители; для наибольшей — с полного и удаляйте.\n• В ответ про длину берите len(a), а не сам список.",
        ),
    ),
)