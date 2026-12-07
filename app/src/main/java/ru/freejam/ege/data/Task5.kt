package ru.freejam.ege.data

/**
 * Task 5 (algorithm analysis) — the two templates from the paper notes.
 * Conditions are paraphrased; the code and the answers were run and cross-checked against published
 * official solutions (задание 5: двоичные преобразования → 8; другие системы счисления → 162).
 */
val Task5Sheet = Cheatsheet(
    id = "task-5",
    title = "Задание 5. Анализ алгоритмов",
    lead = "Программа перебирает N и строит по нему число R. Перебор идёт по возрастанию, поэтому первое подходящее N — искомое.",
    basicCode = """
        for n in range(1, 10000):
            # строим запись числа N и преобразуем её по правилу
            r = ...
            if <условие на r>:
                print(n)
                break
    """.trimIndent(),
    warning = "Перебирайте N по возрастанию и прерывайте цикл (break) на первом подходящем числе — тогда найденное N будет минимальным.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Двоичные числа",
            lead = "Условие: строится двоичная запись N. Если сумма цифр чётна, справа дописывается 0, иначе 1; затем два левых разряда заменяются на 10 (при чётной сумме) или на 11. Найдите минимальное N, при котором R не меньше 16.",
            examples = listOf(
                CodeExample(
                    caption = "Перебор N с построением R",
                    code = """
                        for n in range(1, 10000):
                            s2 = f'{n:b}'
                            if s2.count('1') % 2 == 0:
                                s2 += '0'
                                s2 = '10' + s2[2:]
                            else:
                                s2 += '1'
                                s2 = '11' + s2[2:]
                            r = int(s2, 2)
                            if r >= 16:
                                print(n)
                                break
                    """.trimIndent(),
                    result = "8",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Другие системы счисления (троичная)",
            lead = "Условие: строится троичная запись N. Если N делится на 3, к записи дописываются две последние троичные цифры; иначе остаток от деления на 3 умножается на 5 и его троичная запись дописывается в конец. Найдите максимальное R, не превышающее 173.",
            examples = listOf(
                CodeExample(
                    caption = "Перевод в троичную и сбор всех R",
                    code = """
                        def f(n):
                            s = ''
                            while n > 0:
                                s = str(n % 3) + s
                                n //= 3
                            return s

                        c = set()
                        for n in range(1, 100):
                            s = f(n)
                            if n % 3 == 0:
                                s = s + s[-2:]
                            else:
                                s = s + f((n % 3) * 5)
                            r = int(s, 3)
                            if r <= 173:
                                c.add(r)
                        print(max(c))
                    """.trimIndent(),
                    result = "162",
                ),
                CodeExample(
                    caption = "Проверка на примерах из условия",
                    code = """
                        def f(n):
                            s = ''
                            while n > 0:
                                s = str(n % 3) + s
                                n //= 3
                            return s

                        print(f(11), '->', int(f(11) + f(11 % 3 * 5), 3))
                        print(f(6), '->', int(f(6) + f(6)[-2:], 3))
                    """.trimIndent(),
                    result = "102 -> 307\n20 -> 60",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Важные моменты",
            lead = "• Свой перевод в систему счисления — функция с остатками от деления.\n• Бинарная запись: f'{n:b}', троичная: своя функция f(n).\n• Ответ — первое подходящее N при переборе по возрастанию.\n• Не забывайте break, иначе найдётся не минимальное значение.",
        ),
    ),
)
