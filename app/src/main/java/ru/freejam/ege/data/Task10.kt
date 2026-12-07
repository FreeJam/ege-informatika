package ru.freejam.ege.data

/**
 * Task 10 (search in a text document). The course archive has no separate lesson for it,
 * so the sheet is written from the official task wording (демоверсия 2027) and checked by running.
 */
val Task10Sheet = Cheatsheet(
    id = "task-10",
    title = "Задание 10. Поиск в текстовом документе",
    lead = "Задание выполняется в текстовом редакторе: нужно определить, сколько раз в документе встречается слово, сочетание символов или шаблон. Такой подсчёт легко проверить программой.",
    basicCode = """
        Ctrl+F — поиск, Ctrl+H — замена.
        Флажки «Слово целиком» и «С учётом регистра» меняют результат.
    """.trimIndent(),
    warning = "Образец может входить в другое слово: «кот» встречается и внутри «котёнок». Флажок «Слово целиком» это исключает, а «С учётом регистра» отличает «Дом» от «дом».",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Три частых случая",
            lead = "Подстрока, вхождения с перекрытиями и слово целиком дают разные числа — проверяйте, что именно спрашивают.",
            examples = listOf(
                CodeExample(
                    caption = "Подстрока: обычный поиск не считает перекрытия",
                    code = """
                        import re
                        s = 'аааа'
                        print(s.count('аа'))                 # без перекрытий
                        print(len(re.findall('(?=аа)', s)))  # с перекрытиями
                    """.trimIndent(),
                    result = "2\n3",
                ),
                CodeExample(
                    caption = "Слово целиком, а не часть другого слова",
                    code = """
                        import re
                        u = 'кот котёнок кот'
                        print(len(re.findall(r'\bкот\b', u)))
                    """.trimIndent(),
                    result = "2",
                ),
                CodeExample(
                    caption = "Регистр: обычный поиск и поиск без учёта регистра",
                    code = """
                        import re
                        v = 'Дом дом ДОМ'
                        print(v.count('дом'), len(re.findall('дом', v, re.I)))
                    """.trimIndent(),
                    result = "1 3",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Полезные конструкции",
            lead = "Короткая памятка для проверки ответа.",
            rows = listOf(
                TaskCodeRow("Сколько раз встречается сочетание", "s.count(x)", "аааа → 2"),
                TaskCodeRow("Вхождения с перекрытиями", "len(re.findall('(?=x)', s))", "аааа → 3"),
                TaskCodeRow("Слово целиком", "len(re.findall(r'\\bслово\\b', s))", "кот котёнок кот → 2"),
                TaskCodeRow("Без учёта регистра", "len(re.findall('x', s, re.I))", "Дом дом ДОМ → 3"),
                TaskCodeRow("Как в Excel: через длину строки", "(len(s) - len(s.replace(x, ''))) // len(x)", "мама мыла раму мама → 4"),
                TaskCodeRow("Сколько строк содержат образец", "sum(x in line for line in lines)", "2 из 3 строк"),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Важные моменты",
            lead = "• Ctrl+F — поиск, Ctrl+H — замена: редактор сам показывает число вхождений.\n• Флажок «Слово целиком» убирает совпадения внутри других слов.\n• Флажок «С учётом регистра» отличает «Дом» от «дом».\n• В электронных таблицах то же считается через ДЛСТР и ПОДСТАВИТЬ или через СЧЁТЕСЛИ.",
        ),
    ),
)
