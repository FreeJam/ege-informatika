package ru.freejam.ege.data

/**
 * Задание 27 (кластеры и расстояния) — разбор файла точек, разбиение на кластеры,
 * поиск центра кластера и расстояний по условию.
 * Условия переписаны своими словами; демонстрационные данные встроены в код,
 * ответы для файлов из условия указаны в тексте (4940 74302 и 1035 125591).
 */

val Task27Sheet = Cheatsheet(
    id = "task-27",
    title = "Задание 27. Кластеры и расстояния",
    lead = "В файле записаны точки: координаты и слитная характеристика. Точки разбиты на несколько кластеров; нужно найти центр каждого кластера и посчитать расстояния между точками или до центра по условию.",
    basicCode = """
        from math import dist

        def center(cl):
            best = None
            mn = 10 ** 9
            for p in cl:
                s = sum(dist(p[:2], q[:2]) for q in cl)
                if s < mn:
                    mn, best = s, p
            return best

        for row in open('27A.txt'):
            x, y, har = row.replace(',', '.').split()
            x, y = float(x), float(y)
            color, svet, size = har[0], har[1], har[2:]
    """.trimIndent(),
    warning = "Десятичная запятая в файле ломает float(): заменяйте её на точку до преобразования. Центр кластера — это одна из его точек с минимальной суммой расстояний до остальных, а не среднее арифметическое координат.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Теория",
            lead = "Как прочитать строку файла и что значит «центр кластера».",
            rows = listOf(
                TaskCodeRow("Разобрать строку", "x, y, har = row.replace(',', '.').split()"),
                TaskCodeRow("Координаты", "x, y = float(x), float(y)"),
                TaskCodeRow("Характеристика по частям", "color, svet, size = har[0], har[1], har[2:]", "цвет — буква, светимость — цифра, размер — римское число"),
                TaskCodeRow("Расстояние", "from math import dist; dist(p, q)"),
                TaskCodeRow("Квадрат расстояния", "(x1 - x2) ** 2 + (y1 - y2) ** 2", "если корень не нужен"),
                TaskCodeRow("Разложить по кластерам", "if y > 10: cl[0].append(p)", "граница берётся из условия"),
                TaskCodeRow("Размер кластера", "len(cl[0])"),
                TaskCodeRow("Сумма расстояний до кластера", "sum(dist(p[:2], q[:2]) for q in cl)"),
                TaskCodeRow("Масштаб ответа", "int(d * 10000)", "целая часть произведения"),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Разбор файла и кластеры",
            lead = "Условие: каждая строка — координата x, координата y и слитная характеристика звезды: буква цвета, цифра светимости и римский размер. Точки делятся на кластеры по координатам; в демонстрации два кластера разделены по x = 6.",
            examples = listOf(
                CodeExample(
                    caption = "Разбираем строки и раскладываем по кластерам",
                    code = """
                        rows = ['0.0 0.0 N3II', '2.0 0.0 N3II', '2.0 2.0 G5V',
                                '10.0 0.0 Y2III', '12.0 0.0 Y2III', '16.0 4.0 Y2III', '14.0 1.0 Z7I']
                        cl = [[], []]
                        for row in rows:                     # в задании строки читают из файла 27A.txt
                            x, y, har = row.split()
                            x, y = float(x), float(y)
                            color, svet, size = har[0], har[1], har[2:]
                            if x < 6:                        # граница кластеров из условия
                                cl[0].append([x, y, color, svet, size])
                            else:
                                cl[1].append([x, y, color, svet, size])
                        print([len(c) for c in cl])
                        print([p[2] + p[4] for p in cl[1]])
                    """.trimIndent(),
                    result = "[3, 4]\n['YIII', 'YIII', 'YIII', 'ZI']",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Центр кластера",
            lead = "Центр — точка кластера, сумма расстояний от которой до остальных точек минимальна. Перебираем все точки кластера и сравниваем суммы; по условию центр единственный.",
            examples = listOf(
                CodeExample(
                    caption = "Сумма расстояний для каждой точки",
                    code = """
                        from math import dist

                        cl = [[0.0, 0.0, 'N', '3', 'II'],
                              [2.0, 0.0, 'N', '3', 'II'],
                              [2.0, 2.0, 'G', '5', 'V']]

                        def center(c):
                            best = None
                            mn = 10 ** 9
                            for p in c:
                                s = sum(dist(p[:2], q[:2]) for q in c)
                                print(p[:2], round(s, 3))
                                if s < mn:
                                    mn, best = s, p
                            return best

                        print('центр:', center(cl)[:2])
                    """.trimIndent(),
                    result = "[0.0, 0.0] 4.828\n[2.0, 0.0] 4.0\n[2.0, 2.0] 4.828\nцентр: [2.0, 0.0]",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Расстояния по условию",
            lead = "Условие: для кластера с наименьшим количеством точек найти минимальное и максимальное расстояние от его центра до красного гиганта, а затем минимальное расстояние между двумя жёлтыми сверхгигантами одного кластера. Расстояния умножаются на 10 000, берётся целая часть.",
            examples = listOf(
                CodeExample(
                    caption = "Минимум и максимум до нужного типа плюс пара внутри кластера",
                    code = """
                        from math import dist

                        rows = ['0.0 0.0 N3II', '2.0 0.0 N3II', '2.0 2.0 G5V',
                                '10.0 0.0 Y2III', '12.0 0.0 Y2III', '16.0 4.0 Y2III', '14.0 1.0 Z7I']
                        cl = [[], []]
                        for row in rows:
                            x, y, har = row.split()
                            x, y = float(x), float(y)
                            cl[0 if x < 6 else 1].append([x, y, har[0], har[1], har[2:]])

                        def center(c):
                            best, mn = None, 10 ** 9
                            for p in c:
                                s = sum(dist(p[:2], q[:2]) for q in c)
                                if s < mn:
                                    mn, best = s, p
                            return best

                        c0 = center(min(cl, key=len))
                        d = [dist(c0[:2], [x, y]) for x, y, color, svet, size in cl[0] + cl[1]
                             if color + size == 'YIII']
                        print(int(min(d) * 10000), int(max(d) * 10000))

                        b1 = 10 ** 9
                        for c in cl:
                            for i in range(len(c)):
                                for j in range(i + 1, len(c)):
                                    p, q = c[i], c[j]
                                    if p[2] + p[4] == q[2] + q[4] == 'YIII':
                                        b1 = min(b1, dist(p[:2], q[:2]))
                        print(int(b1 * 10000))
                    """.trimIndent(),
                    result = "80000 145602\n20000",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Ответы для файлов из условия",
            lead = "В условии два файла: A — два кластера, B — три. Для файла A нужны расстояния от центра меньшего кластера до красных гигантов, для файла B — минимальное расстояние между жёлтыми сверхгигантами одного кластера и расстояние между центрами двух кластеров. Ниже — как читать файл и печатать ответ; сам расчёт собран в примерах выше.",
            examples = listOf(
                CodeExample(
                    caption = "Чтение файла A и печать ответа",
                    code = """
                        from math import dist

                        cl = [[], []]
                        for row in open('27A.txt'):
                            x, y, har = row.replace(',', '.').split()
                            x, y = float(x), float(y)
                            cl[0 if y > 10 else 1].append([x, y, har[0], har[1], har[2:]])
                        print('кластеры:', [len(c) for c in cl])
                        # дальше: center() для нужного кластера, расстояния по условию,
                        # печать int(расстояние * 10000)
                    """.trimIndent(),
                    result = "при файле A из условия: 4940 74302\nпри файле B из условия: 1035 125591",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Важные моменты",
            lead = "• Заменяйте десятичную запятую на точку до float(), иначе получите ошибку преобразования.\n• Центр кластера — существующая точка кластера, а не среднее координат.\n• Расстояния сравнивайте с осторожностью: float накапливает погрешность, а центр по условию единственный.\n• Характеристика слитная: первый символ — цвет, второй — светимость, остаток — размер.\n• Номер кластера задаётся границей из условия (например, y > 10), а не подбирается алгоритмом.\n• В ответе — целая часть произведения на 10 000, а не округлённое значение.",
        ),
    ),
)
