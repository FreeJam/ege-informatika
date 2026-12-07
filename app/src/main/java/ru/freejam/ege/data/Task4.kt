package ru.freejam.ege.data

/**
 * Task 4 (Fano condition) — coding theory, prefix check, code tree and runnable examples.
 * Conditions are paraphrased; the theory and the two brute-force tasks follow the course archive
 * (условие Фано, равномерные и неравномерные коды, дерево кодов). All snippets were run and checked.
 */
val Task4Sheet = Cheatsheet(
    id = "task-4",
    title = "Задание 4. Условие Фано",
    lead = "Код — система соответствия символов алфавита кодовым словам из 0 и 1. Равномерный код — все слова одной длины; неравномерный — разной. Однозначное декодирование возможно, если выполняется условие Фано: ни одно кодовое слово не является началом другого.",
    basicCode = """
        codes = {"А": "0", "Б": "10", "В": "11"}
        ok = all(not b.startswith(a) for a in codes.values() for b in codes.values() if a != b)
        print(ok)
    """.trimIndent(),
    warning = "Условие Фано — достаточное, но не необходимое условие однозначного декодирования. При декодировании с конца проверяют обратное условие Фано: ни одно слово не является концом другого. В переборе идите по длине слова, затем по числовому значению.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Кодирование и декодирование",
            lead = "При кодировании каждому символу сопоставляется кодовое слово; биты записываются подряд. При декодировании биты разбираются на слова по кодовой таблице.",
            examples = listOf(
                CodeExample(
                    caption = "Равномерный код: слово в биты",
                    code = """
                        codes = {"А": "00", "Б": "01", "В": "10", "Г": "11"}
                        s = "БАВГ"
                        bits = ""
                        for ch in s:
                            bits += codes[ch]
                        print(bits)
                    """.trimIndent(),
                    result = "01001011",
                ),
                CodeExample(
                    caption = "Равномерный код: биты в слово",
                    code = """
                        codes = {"А": "00", "Б": "01", "В": "10", "Г": "11"}
                        d = {v: k for k, v in codes.items()}
                        s = "01001011"
                        out = ""
                        for i in range(0, len(s), 2):
                            out += d[s[i:i+2]]
                        print(out)
                    """.trimIndent(),
                    result = "БАВГ",
                ),
                CodeExample(
                    caption = "Неравномерный код: длины разные",
                    code = """
                        codes = {"А": "0", "Б": "10", "В": "11"}
                        s = "АБВА"
                        bits = ""
                        for ch in s:
                            bits += codes[ch]
                        print(bits, len(bits))
                    """.trimIndent(),
                    result = "010110 6",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Условие Фано: проверка префиксности",
            lead = "Кодовая таблица однозначно декодируется, если никакое кодовое слово не является началом другого. Это и есть условие Фано. Проверяем все пары слов.",
            examples = listOf(
                CodeExample(
                    caption = "Условие Фано выполняется",
                    code = """
                        codes = {"К": "0", "А": "10", "Ш": "11"}
                        ok = True
                        for a in codes.values():
                            for b in codes.values():
                                if a != b and b.startswith(a):
                                    ok = False
                        print(ok)
                    """.trimIndent(),
                    result = "True",
                ),
                CodeExample(
                    caption = "Нарушение: 0 — начало 01",
                    code = """
                        codes = {"К": "0", "А": "01", "Ш": "11"}
                        ok = True
                        for a in codes.values():
                            for b in codes.values():
                                if a != b and b.startswith(a):
                                    ok = False
                        print(ok)
                    """.trimIndent(),
                    result = "False",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Дерево кодов",
            lead = "Кодовые слова — пути в двоичном дереве: 0 — левая ветвь, 1 — правая. Условие Фано означает, что кодовое слово не лежит на пути другого. Свободные ветви дерева можно посчитать.",
            examples = listOf(
                CodeExample(
                    caption = "Сколько свободных ветвей на глубине",
                    code = """
                        codes = ["000", "001", "10", "11"]
                        L = max(len(c) for c in codes)
                        free = 2 ** L - sum(2 ** (L - len(c)) for c in codes)
                        print(L, free)
                    """.trimIndent(),
                    result = "3 2",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Однозначное декодирование",
            lead = "Если условие Фано выполняется, сообщение без пробелов разбирается однозначно: идём слева направо и берём самое короткое подходящее кодовое слово.",
            examples = listOf(
                CodeExample(
                    caption = "Разбор битов на буквы",
                    code = """
                        codes = {"А": "0", "Б": "10", "В": "11"}
                        s = "0101100"
                        out = ""
                        i = 0
                        while i < len(s):
                            for k, v in codes.items():
                                if s.startswith(v, i):
                                    out += k
                                    i += len(v)
                                    break
                        print(out)
                    """.trimIndent(),
                    result = "АБВАА",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Перебор кодового слова по условию Фано",
            lead = "Шаблон перебора: известны слова части букв, нужен кратчайший код ещё одной буквы так, чтобы весь алфавит поместился в дерево. Перебираем длину n, затем число x от 0 до 2**n − 1, проверяем префиксность и свободное место.",
            examples = listOf(
                CodeExample(
                    caption = "Задание: буквы Л, Е, Г, О, Н, И; найти код Н",
                    code = """
                        known = {"Л": "000", "Е": "001", "Г": "10", "О": "11"}

                        def is_fano(codes):
                            for a in codes:
                                for b in codes:
                                    if a != b and b.startswith(a):
                                        return False
                            return True

                        for n in range(1, 6):
                            for x in range(2 ** n):
                                c = f'{x:0{n}b}'
                                codes = list(known.values()) + [c]
                                if len(set(codes)) == len(codes) and is_fano(codes) and sum(2 ** -len(z) for z in codes) < 1:
                                    print("Н", c)
                                    break
                            else:
                                continue
                            break
                    """.trimIndent(),
                    result = "Н 010",
                ),
                CodeExample(
                    caption = "Задание: буквы Ф, Л, Э, Ш; найти код Э",
                    code = """
                        known = {"Ф": "0", "Л": "110", "Ш": "101"}

                        def is_fano(codes):
                            for a in codes:
                                for b in codes:
                                    if a != b and b.startswith(a):
                                        return False
                            return True

                        for n in range(1, 6):
                            for x in range(2 ** n):
                                c = f'{x:0{n}b}'
                                codes = list(known.values()) + [c]
                                if len(set(codes)) == len(codes) and is_fano(codes) and sum(2 ** -len(z) for z in codes) < 1:
                                    print("Э", c)
                                    break
                            else:
                                continue
                            break
                    """.trimIndent(),
                    result = "Э 100",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Полезные конструкции",
            lead = "Короткая памятка: что написать для типовой задачи на условие Фано.",
            rows = listOf(
                TaskCodeRow("Равномерный код", "codes = {\"А\": \"00\", \"Б\": \"01\"}", "у всех слов длина 2"),
                TaskCodeRow("Неравномерный код", "codes = {\"А\": \"0\", \"Б\": \"10\"}", "длины разные"),
                TaskCodeRow("Кодирование слова", "bits = \"\".join(codes[ch] for ch in s)"),
                TaskCodeRow("Декодирование", "s.startswith(v, i) → out += k; i += len(v)"),
                TaskCodeRow("Условие Фано", "all(not b.startswith(a) for a in codes for b in codes if a != b)"),
                TaskCodeRow("Обратное условие Фано", "all(not b.endswith(a) for a in codes for b in codes if a != b)"),
                TaskCodeRow("Свободные ветви", "2 ** L - sum(2 ** (L - len(c)) for c in codes)"),
                TaskCodeRow("Перебор кода", "for n in range(1, 8): for x in range(2 ** n):"),
                TaskCodeRow("Кратчайший код", "первое подходящее слово при переборе по длине"),
            ),
        ),
        SheetSection(
            number = 7,
            title = "Важные моменты",
            lead = "• Равномерный код — все слова одной длины; неравномерный — разной.\n• Условие Фано: ни одно слово не является началом другого.\n• Условие Фано достаточно, но не необходимо для однозначного декодирования.\n• При разборе с конца нужно обратное условие Фано: ни одно слово не является концом другого.\n• Дерево кодов растёт вширь: свободную ветвь делят, чтобы поместить все буквы.\n• Перебор ведётся по длине, затем по числовому значению; первое подходящее слово и есть ответ.",
        ),
    ),
)