package ru.freejam.ege.data

/**
 * Task 8 (combinatorics) — three templates from the paper notes: alphabetical list, product(), permutations().
 * Conditions paraphrased; every snippet was run and its answer matches published official solutions
 * (23589 — ЕГКР 13.12.2025; 1944 — досрочная волна 2025; 185760 — перестановки слова СОРТИРОВКА).
 */
val Task8Sheet = Cheatsheet(
    id = "task-8",
    title = "Задание 8. Комбинаторика",
    lead = "Три шаблона: перебор слов по алфавиту, подсчёт слов с ограничениями и перестановки букв слова.",
    basicCode = """
        from itertools import *
        # product  — буквы могут повторяться
        # permutations — буквы не повторяются, важен порядок
    """.trimIndent(),
    warning = "Начинайте нумерацию с 1: enumerate(..., 1). Иначе номер слова в списке будет на единицу меньше.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Слова в алфавитном порядке",
            lead = "Условие: все шестибуквенные слова из букв Г, Р, А, Н, И, Т записаны в алфавитном порядке и пронумерованы. Найдите номер первого слова с нечётным номером, которое не начинается с А, И или Г и содержит ровно одну букву А.",
            examples = listOf(
                CodeExample(
                    caption = "Перебор по алфавиту с нумерацией",
                    code = """
                        from itertools import *

                        ch = sorted('ГРАНИТ')
                        for i, w in enumerate(product(ch, repeat=6), 1):
                            if i % 2 == 1 and w[0] not in 'АИГ' and w.count('А') == 1:
                                print(i)
                                break
                    """.trimIndent(),
                    result = "23589",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Слова с ограничениями (product)",
            lead = "Условие: Виктор использует 5-буквенные слова из букв Д, Г, И, А, Ш, Э, причём слово не должно начинаться с гласной и не должно заканчиваться согласной. Сколько разных кодовых слов может быть?",
            examples = listOf(
                CodeExample(
                    caption = "Проверяем первую и последнюю буквы",
                    code = """
                        from itertools import *

                        cnt = 0
                        for i in product('ДГИАШЭ', repeat=5):
                            s = ''.join(i)
                            if s[0] not in 'АИЭ' and s[-1] not in 'ДГШ':
                                cnt += 1
                        print(cnt)
                    """.trimIndent(),
                    result = "1944",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Перестановки (permutations)",
            lead = "Условие: составляются коды перестановкой букв слова СОРТИРОВКА, при этом никакие три согласные или три гласные буквы не должны стоять рядом. Сколько различных кодов получится?",
            examples = listOf(
                CodeExample(
                    caption = "Заменяем согласные на 1, гласные на 2 и ищем три подряд",
                    code = """
                        from itertools import *

                        cnt = 0
                        for i in set(permutations('СОРТИРОВКА')):
                            s = ''.join(i)
                            for x in 'СРТВК':
                                s = s.replace(x, '1')
                            for x in 'ОИА':
                                s = s.replace(x, '2')
                            if '111' not in s and '222' not in s:
                                cnt += 1
                        print(cnt)
                    """.trimIndent(),
                    result = "185760",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Важные моменты",
            lead = "• product — буквы повторяются, permutations — нет.\n• Для перестановок с повторяющимися буквами берите set(), иначе слово посчитается несколько раз.\n• Нумерация слов в списке начинается с 1.\n• Проверка «три подряд» удобна через замену букв на разные символы.",
        ),
    ),
)
