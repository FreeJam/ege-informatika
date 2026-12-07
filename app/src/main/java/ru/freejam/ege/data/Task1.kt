package ru.freejam.ege.data

/**
 * Задание 1 — схема дорог и таблица протяжённости.
 * Условие переписано своими словами; шаблон из конспекта (перебор перестановок названий пунктов).
 * Оба примера выполнены на Python: раскладка букв и ответ 16 сходятся с ответом источника.
 */
val Task1Sheet = Cheatsheet(
    id = "task-1",
    title = "Задание 1. Схема дорог и таблица",
    lead = "В таблице для каждого пункта перечислены номера пунктов, с которыми он соединён, и протяжённости этих дорог. Номера в таблице никак не связаны с буквами на графе. Сначала находят такую раскладку букв по номерам, при которой все дороги графа есть в таблице, и только потом берут расстояния.",
    basicCode = """
        from itertools import *

        # tab[i] - номера пунктов, соединённых с пунктом i+1
        tab = '57 457 46 236 12 348 128 67'.split()

        # все дороги графа, записанные буквами
        pic = 'cg cf gh gd hd db eb ae af fb'.split()

        print(*range(1, 9))
        for var in permutations('abcdefgh'):
            if all(str(var.index(x) + 1) in tab[var.index(y)] for x, y in pic):
                print(*var)
    """.trimIndent(),
    warning = "В tab[i] лежат номера соседей, а не расстояния. Расстояния подставляют уже после того, как найдено соответствие букв и номеров, — иначе строки таблицы читаются неверно.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Теория",
            lead = "Таблица и граф рисовались независимо, поэтому буквы надо «примерить» к номерам перебором.",
            rows = listOf(
                TaskCodeRow("Перебрать раскладки букв", "for var in permutations('abcdefgh'):", "8! = 40320 вариантов"),
                TaskCodeRow("Номер пункта для буквы", "var.index(x) + 1", "буква на 7-м месте → пункт 7"),
                TaskCodeRow("Соседи пункта", "tab[var.index(y)]", "строка с номерами соседей пункта буквы y"),
                TaskCodeRow("Одна дорога", "\"5\" in tab[2]", "у пункта 3 есть сосед 5"),
                TaskCodeRow("Все дороги сразу", "all(условие for x, y in pic)", "проверяется весь список дорог"),
                TaskCodeRow("Протяжённость дороги", "d[(6, 8)]", "13 км между пунктами 6 и 8"),
                TaskCodeRow("Ответ на задачу", "d[(6, 8)] + d[(2, 4)]", "16"),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Шаблон: перебор перестановок",
            lead = "Буквы из pic переставляют по номерам пунктов. Как только для каждой дороги номер соседа нашёлся в нужной строке таблицы — раскладка найдена.",
            examples = listOf(
                CodeExample(
                    caption = "Ищем раскладку букв по номерам",
                    code = """
                        from itertools import *

                        tab = '57 457 46 236 12 348 128 67'.split()
                        pic = 'cg cf gh gd hd db eb ae af fb'.split()

                        print(*range(1, 9))
                        for var in permutations('abcdefgh'):
                            if all(str(var.index(x) + 1) in tab[var.index(y)] for x, y in pic):
                                print(*var)
                    """.trimIndent(),
                    result = "1 2 3 4 5 6 7 8\na b h d e g f c",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Пример: расстояния и ответ",
            lead = "Когда раскладка известна, расстояния берут из словаря по паре номеров. Дороги в таблице записаны один раз, поэтому пару номеров перед поиском сортируют.",
            examples = listOf(
                CodeExample(
                    caption = "Расстояния G–C и B–D и их сумма",
                    code = """
                        from itertools import *

                        tab = '57 457 46 236 12 348 128 67'.split()
                        pic = 'cg cf gh gd hd db eb ae af fb'.split()
                        d = {(1, 5): 30, (1, 7): 5, (2, 4): 3, (2, 5): 2, (2, 7): 39,
                             (3, 4): 21, (3, 6): 1, (4, 6): 8, (6, 8): 13, (7, 8): 53}

                        def w(a, b):
                            return d.get((a, b), d.get((b, a)))

                        for var in permutations('abcdefgh'):
                            if all(str(var.index(x) + 1) in tab[var.index(y)] for x, y in pic):
                                p = {ch: i + 1 for i, ch in enumerate(var)}
                                print(w(p['g'], p['c']), w(p['b'], p['d']),
                                      w(p['g'], p['c']) + w(p['b'], p['d']))
                    """.trimIndent(),
                    result = "13 3 16",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Важные моменты",
            lead = "• Буквы и номера пунктов независимы: сначала перебор раскладок, потом расстояния.\n• Проверять надо все дороги из pic, а не одну — иначе подойдёт лишняя раскладка.\n• В таблице дорога записана в строке каждого из двух своих пунктов.\n• Расстояния берут по номерам, а не по буквам.\n• Ответ в задании — целое число, сумму пишите без пробелов и знаков.",
        ),
    ),
)