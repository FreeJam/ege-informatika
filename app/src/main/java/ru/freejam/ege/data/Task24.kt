package ru.freejam.ege.data

/**
 * Задание 24 (строки) — максимальная и минимальная подстрока, регулярные выражения, сплиты.
 * Условия переписаны своими словами; в примерах строка записана прямо в коде, поэтому
 * каждый сниппет проверяется запуском без файла. В самом задании её читают из 24.txt.
 */

val Task24Sheet = Cheatsheet(
    id = "task-24",
    title = "Задание 24. Обработка строк",
    lead = "Дан файл из одной длинной строки. Нужно найти самую длинную или самую короткую непрерывную цепочку символов с условием на количество вхождений, цифры или вид подстроки — либо вытащить все такие цепочки регулярным выражением.",
    basicCode = """
        s = open('24.txt').readline()

        # 1) два указателя: границы окна двигаются только вперёд
        l = 0
        for r in range(len(s)):
            ...

        # 2) регулярное выражение: сразу отдаёт все подходящие куски
        from re import finditer
        for m in finditer(<шаблон>, s):
            print(m.group(), len(m.group()))
    """.trimIndent(),
    warning = "Двойной цикл по всем парам индексов на файле в сотни тысяч символов не успевает: берите два указателя или регулярное выражение. В примерах строка записана прямо в коде, в самом задании её читают через s = open('24.txt').readline().",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Теория",
            lead = "Приёмы, которые нужны почти в любом варианте задания 24.",
            rows = listOf(
                TaskCodeRow("Строка файла", "s = open('24.txt').readline()", "без перевода строки в конце"),
                TaskCodeRow("Длина строки", "len(s)"),
                TaskCodeRow("Сколько раз встречается", "s.count('RSQ')"),
                TaskCodeRow("Заменить группу символов", "s.replace('BC', 'B C')", "BC → B, пробел, C"),
                TaskCodeRow("Кусок строки с i по j", "cut = s[i:j + 1]"),
                TaskCodeRow("Все вхождения по шаблону", "for m in finditer(match, s):"),
                TaskCodeRow("Найденный кусок", "m.group()"),
                TaskCodeRow("Последний символ куска", "cut[-1] != 'Q'"),
                TaskCodeRow("Разбить по пробелу", "parts = s.split()"),
                TaskCodeRow("Длины кусков", "d = [len(x) for x in parts]"),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Максимальная длина подстроки",
            lead = "Условие: строка из десятичных цифр и заглавных латинских букв. Нужна самая длинная цепочка подряд идущих символов, в которой ровно 35 букв S, первым символом стоит чётная цифра, а других чётных цифр внутри нет. В демонстрации число S уменьшено до 3.",
            examples = listOf(
                CodeExample(
                    caption = "Два указателя: окно расширяем справа",
                    code = """
                        s = '24S3S1AS8S7'          # в задании эту строку читают из 24.txt
                        for c in '02468':
                            s = s.replace(c, '2')  # все чётные цифры стали одинаковыми
                        print(s)
                        k = 3                      # в задании было 35
                        l = 0
                        ks = 0
                        maxx = 0
                        for r in range(len(s)):
                            if s[r] == 'S':
                                ks += 1
                            if s[r] == '2':        # новая чётная цифра — окно начинается заново
                                l = r
                                ks = 0
                            if s[l] == '2' and ks == k:
                                maxx = max(maxx, r - l + 1)
                        print(maxx)
                    """.trimIndent(),
                    result = "22S3S1AS2S7\n7",
                ),
                CodeExample(
                    caption = "Проверка двойным циклом на той же строке",
                    code = """
                        s = '24S3S1AS8S7'          # в задании эту строку читают из 24.txt
                        for c in '02468':
                            s = s.replace(c, '2')
                        k = 3
                        best = 0
                        for i in range(len(s)):
                            for j in range(i, len(s)):
                                cut = s[i:j + 1]
                                if cut[0] != '2' or '2' in cut[1:] or cut.count('S') > k:
                                    break
                                if cut.count('S') == k:
                                    best = max(best, len(cut))
                        print(best)
                    """.trimIndent(),
                    result = "7",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Минимальная длина подстроки",
            lead = "Условие: строка из букв F, G, Q, R, S, W. Нужна самая короткая цепочка, в которой подстрока RSQ встречается ровно 130 раз и которая не заканчивается буквой Q. В демонстрации порог уменьшен до 2.",
            examples = listOf(
                CodeExample(
                    caption = "Два указателя: правый считает вхождения, левый подтягиваем",
                    code = """
                        s = 'FGQRSQRSQWRSQFG'      # в задании эту строку читают из 24.txt
                        k = 2                      # в задании было 130
                        l = 0
                        c = 0
                        minn = len(s) + 1
                        for r in range(len(s)):
                            if s[r - 2:r + 1] == 'RSQ':
                                c += 1
                            while c > k:           # вхождений стало слишком много — подтягиваем левый край
                                if s[l:l + 3] == 'RSQ':
                                    c -= 1
                                l += 1
                            if c == k and s[r] != 'Q':
                                while s[l:l + 3] != 'RSQ':
                                    l += 1
                                minn = min(minn, r - l + 1)
                        print(minn)
                    """.trimIndent(),
                    result = "7",
                ),
                CodeExample(
                    caption = "Проверка двойным циклом",
                    code = """
                        s = 'FGQRSQRSQWRSQFG'      # в задании эту строку читают из 24.txt
                        k = 2
                        best = len(s)
                        for i in range(len(s) - 2):
                            for j in range(len(s), i, -1):
                                cut = s[i:j]
                                if cut.count('RSQ') < k:
                                    break
                                if cut.count('RSQ') == k and cut[-1] != 'Q':
                                    best = min(best, len(cut))
                        print(best)
                    """.trimIndent(),
                    result = "7",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Подстрока — запись числа",
            lead = "Условие: строка из цифр и заглавных букв. Нужна самая длинная цепочка, являющаяся записью чётного 14-ричного числа: первая цифра не 0, последняя — чётная (0, 2, 4, 6, 8, A, C). Ответ — количество значащих цифр в записи.",
            examples = listOf(
                CodeExample(
                    caption = "Регулярное выражение с первой и последней цифрой",
                    code = """
                        from re import finditer
                        s = 'E12A34C5D6A7C99E'      # в задании эту строку читают из 24.txt
                        match = '[1-9A-D][0-9A-D]*[02468AC]'
                        ans = [m.group() for m in finditer(match, s)]
                        print(ans)
                        print(max(len(x) for x in ans))
                    """.trimIndent(),
                    result = "['12A34C5D6A7C']\n12",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Подстрока — арифметическое выражение",
            lead = "Условие: строка из цифр 0, 7, 8, 9 и знаков «-» и «*». Нужна самая длинная цепочка, являющаяся корректным выражением с целыми неотрицательными числами: без ведущих нулей, знаки операций не стоят рядом. Ответ — количество символов.",
            examples = listOf(
                CodeExample(
                    caption = "Число как группа и повторение «знак + число»",
                    code = """
                        from re import finditer
                        s = 'XX789*700-9#0*0-78YY'   # в задании эту строку читают из 24.txt
                        num = '([789][0789]*|0)'
                        match = num + '([-*]' + num + ')+'
                        ans = [m.group() for m in finditer(match, s)]
                        print(ans)
                        print(max(len(x) for x in ans))
                    """.trimIndent(),
                    result = "['789*700-9', '0*0-78']\n9",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Сплиты: ограниченное число повторов",
            lead = "Условие: строка из букв A, B, C, D, E, F. Нужна самая длинная цепочка, в которой пара BC встречается не больше 180 раз. Приём: разрезать строку по BC и сложить длины соседних кусков. В демонстрации порог равен 2.",
            examples = listOf(
                CodeExample(
                    caption = "Разрезаем по BC и складываем k + 1 кусок",
                    code = """
                        s = 'ABCDBCEFFBCAADBCBCD'   # в задании эту строку читают из 24.txt
                        k = 2                       # в задании было 180
                        parts = s.replace('BC', 'B C').split()
                        d = [len(x) for x in parts]
                        print(parts)
                        print(max(sum(d[i:i + k + 1]) for i in range(len(d) - k)))
                    """.trimIndent(),
                    result = "['AB', 'CDB', 'CEFFB', 'CAADB', 'CB', 'CD']\n13",
                ),
            ),
        ),
        SheetSection(
            number = 7,
            title = "Важные моменты",
            lead = "• Два указателя работают, только если окно двигается в одну сторону: l никогда не возвращается назад.\n• В задаче на максимум удобно свести группу символов к одному: например, все чётные цифры заменить на 2.\n• В регулярном выражении первая цифра задаётся отдельно: [1-9A-D] запрещает ведущий ноль.\n• finditer идёт слева направо, поэтому max(len(...)) даёт самую длинную цепочку.\n• s.split() без аргумента режет по любым пробелам и выбрасывает пустые куски.\n• Ответ в задании 24 — количество символов, а не количество вхождений.",
        ),
    ),
)
