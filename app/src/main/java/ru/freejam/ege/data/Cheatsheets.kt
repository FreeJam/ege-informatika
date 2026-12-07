package ru.freejam.ege.data

/** One runnable example inside a section; [result] is the printed output for the sample data. */
data class CodeExample(val caption: String, val code: String, val result: String? = null)

/** A row of the "useful constructions" table: task on the left, code on the right, optional result under it. */
data class TaskCodeRow(val task: String, val code: String, val result: String? = null)

data class SheetSection(
    val number: Int,
    val title: String,
    val lead: String,
    val examples: List<CodeExample> = emptyList(),
    val rows: List<TaskCodeRow> = emptyList(),
)

data class Cheatsheet(
    val id: String,
    val title: String,
    val lead: String,
    val basicCode: String,
    val warning: String,
    val sections: List<SheetSection>,
)

/** Own text and own examples. Structure follows the usual cheat-sheet layout; every snippet was run and checked. */
val FileReadingSheet = Cheatsheet(
    id = "file-read",
    title = "Чтение данных из файла в Python",
    lead = "Файл открывают функцией open(). Он должен лежать в папке, из которой запускается программа, либо нужен полный путь к нему.",
    basicCode = """
        f = open("data.txt")   # открыть файл
        # команды чтения
        f.close()              # закрыть файл
    """.trimIndent(),
    warning = "В примерах не нужен strip(): int(), split() и map(int, ...) сами игнорируют пробелы и переводы строк.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Одна строка в файле",
            lead = "В файле одна строка с числами.",
            examples = listOf(
                CodeExample(
                    caption = "Вся строка как текст",
                    code = """
                        f = open("data.txt")
                        s = f.readline()
                        print(s)
                        f.close()
                    """.trimIndent(),
                    result = "3 8 1 5",
                ),
                CodeExample(
                    caption = "Строка как список чисел",
                    code = """
                        f = open("data.txt")
                        a = list(map(int, f.readline().split()))
                        print(a)
                        f.close()
                    """.trimIndent(),
                    result = "[3, 8, 1, 5]",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Две строки в файле",
            lead = "В файле две строки с числами. Каждый вызов readline() берёт следующую.",
            examples = listOf(
                CodeExample(
                    caption = "Каждая строка — свой список",
                    code = """
                        f = open("data.txt")
                        a = list(map(int, f.readline().split()))
                        b = list(map(int, f.readline().split()))
                        print(a)
                        print(b)
                        f.close()
                    """.trimIndent(),
                    result = "[3, 8, 1]\n[4, 6]",
                ),
                CodeExample(
                    caption = "В каждой строке по одному числу",
                    code = """
                        f = open("data.txt")
                        a = int(f.readline())
                        b = int(f.readline())
                        print(a + b)
                        f.close()
                    """.trimIndent(),
                    result = "16",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Много строк: цикл for",
            lead = "Цикл for s in f по очереди отдаёт каждую строку файла.",
            examples = listOf(
                CodeExample(
                    caption = "По одному числу в строке",
                    code = """
                        f = open("data.txt")
                        for s in f:
                            n = int(s)
                            print(n * 2)
                        f.close()
                    """.trimIndent(),
                    result = "8\n20\n12",
                ),
                CodeExample(
                    caption = "Несколько чисел в строке",
                    code = """
                        f = open("data.txt")
                        for s in f:
                            a = list(map(int, s.split()))
                            print(sum(a))
                        f.close()
                    """.trimIndent(),
                    result = "6\n9",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Все числа в один список",
            lead = "read() читает весь файл целиком, а split() делит его по любым пробелам и переносам строк.",
            examples = listOf(
                CodeExample(
                    caption = "Весь файл — один список",
                    code = """
                        f = open("data.txt")
                        a = list(map(int, f.read().split()))
                        print(a)
                        f.close()
                    """.trimIndent(),
                    result = "[2, 7, 5]",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Обработка без списка",
            lead = "Числа можно складывать по ходу чтения, не сохраняя их в список.",
            examples = listOf(
                CodeExample(
                    caption = "Сумма всех чисел файла",
                    code = """
                        f = open("data.txt")
                        s = 0
                        for x in f:
                            for num in x.split():
                                s += int(num)
                        print(s)
                        f.close()
                    """.trimIndent(),
                    result = "6",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Полезные конструкции",
            lead = "Короткая памятка: что написать для типовой задачи.",
            rows = listOf(
                TaskCodeRow("Открыть файл", "f = open(\"data.txt\")"),
                TaskCodeRow("Одна строка целиком", "s = f.readline()"),
                TaskCodeRow("Одна строка — список чисел", "a = list(map(int, f.readline().split()))"),
                TaskCodeRow("Все строки — список строк", "lines = f.readlines()"),
                TaskCodeRow("Читать построчно", "for s in f:"),
                TaskCodeRow("В строке одно число", "n = int(s)"),
                TaskCodeRow("В строке несколько чисел", "a = list(map(int, s.split()))"),
                TaskCodeRow("Все числа в один список", "a = list(map(int, f.read().split()))"),
                TaskCodeRow("Сумма всех чисел", "for x in f:  →  for num in x.split(): s += int(num)"),
                TaskCodeRow("Закрыть файл", "f.close()"),
            ),
        ),
        SheetSection(
            number = 7,
            title = "Дополнительные примеры",
            lead = "Те же приёмы в небольших задачах.",
            examples = listOf(
                CodeExample(
                    caption = "Сколько всего чисел",
                    code = """
                        f = open("data.txt")
                        count = 0
                        for x in f:
                            count += len(x.split())
                        print(count)
                        f.close()
                    """.trimIndent(),
                    result = "5",
                ),
                CodeExample(
                    caption = "Наибольшее число",
                    code = """
                        f = open("data.txt")
                        mx = -10**18
                        for x in f:
                            for num in x.split():
                                mx = max(mx, int(num))
                        print(mx)
                        f.close()
                    """.trimIndent(),
                    result = "20",
                ),
                CodeExample(
                    caption = "Все числа списком циклом",
                    code = """
                        f = open("data.txt")
                        a = []
                        for x in f:
                            a += list(map(int, x.split()))
                        print(a)
                        f.close()
                    """.trimIndent(),
                    result = "[10, 20, 30, 40, 50]",
                ),
            ),
        ),
    ),
)

val StringsSheet = Cheatsheet(
    id = "strings",
    title = "Строки и работа с ними",
    lead = "Строка (str) — последовательность символов. Нумерация символов начинается с 0.",
    basicCode = """
        s = "текст"        # создать строку
        print(s[0])        # первый символ
        print(len(s))      # длина строки
    """.trimIndent(),
    warning = "Строку нельзя менять по символам: s[0] = \"X\" вызовет ошибку. Методы не меняют строку, а возвращают новую — её нужно сохранить в переменную.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Создание строк и вывод",
            lead = "Строку можно записать в одинарных или двойных кавычках.",
            examples = listOf(
                CodeExample(
                    caption = "Две строки и их вывод",
                    code = """
                        s = "Python"
                        t = 'ЕГЭ'
                        print(s, t)
                        print("Длина:", len(s))
                    """.trimIndent(),
                    result = "Python ЕГЭ\nДлина: 6",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Индексация символов",
            lead = "Индекс 0 — первый символ. Отрицательные индексы считаются с конца: -1 — последний.",
            examples = listOf(
                CodeExample(
                    caption = "Положительные и отрицательные индексы",
                    code = """
                        s = "PYTHON"
                        print(s[0])
                        print(s[3])
                        print(s[-1])
                        print(s[-2])
                    """.trimIndent(),
                    result = "P\nH\nN\nO",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Срезы строк",
            lead = "Срез s[начало:конец:шаг]: конец не включается, шаг по умолчанию 1, начало или конец можно опустить.",
            examples = listOf(
                CodeExample(
                    caption = "Разные срезы одной строки",
                    code = """
                        s = "PYTHON"
                        print(s[1:4])
                        print(s[:3])
                        print(s[3:])
                        print(s[::2])
                        print(s[::-1])
                    """.trimIndent(),
                    result = "YTH\nPYT\nHON\nPTO\nNOHTYP",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Основные методы строк",
            lead = "Методы и функции, которые встречаются чаще всего.",
            rows = listOf(
                TaskCodeRow("Длина строки", "len(s)", "len(\"ABC\") → 3"),
                TaskCodeRow("Сколько раз встречается подстрока", "s.count(x)", "\"banana\".count(\"a\") → 3"),
                TaskCodeRow("Позиция первого вхождения", "s.find(x)", "\"banana\".find(\"n\") → 2"),
                TaskCodeRow("Замена подстроки", "s.replace(a, b)", "\"112\".replace(\"1\", \"3\") → \"332\""),
                TaskCodeRow("Разбить по пробелам", "s.split()", "\"1 2 3\".split() → ['1', '2', '3']"),
                TaskCodeRow("Верхний регистр", "s.upper()", "\"abc\".upper() → 'ABC'"),
                TaskCodeRow("Нижний регистр", "s.lower()", "\"ABC\".lower() → 'abc'"),
                TaskCodeRow("Убрать пробелы по краям", "s.strip()", "\"  Hi  \".strip() → 'Hi'"),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Проверка подстроки",
            lead = "Оператор in проверяет, содержится ли подстрока в строке; not in — не содержится.",
            examples = listOf(
                CodeExample(
                    caption = "Поиск подстрок",
                    code = """
                        s = "Информатика"
                        print("форм" in s)
                        print("матем" in s)
                        print("физика" not in s)
                    """.trimIndent(),
                    result = "True\nFalse\nTrue",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Работа с цифрами в строке",
            lead = "isdigit() проверяет, что строка состоит только из цифр. Для вычислений строку превращают в число через int().",
            examples = listOf(
                CodeExample(
                    caption = "Цифры, последний символ и число",
                    code = """
                        s = "123456"
                        print(s.isdigit())
                        print(s[-1])
                        print(s[:-1])
                        print(int(s) + 5)
                    """.trimIndent(),
                    result = "True\n6\n12345\n123461",
                ),
            ),
        ),
        SheetSection(
            number = 7,
            title = "Полезные примеры для ЕГЭ",
            lead = "Три типовых приёма: взять символ, посчитать, заменить.",
            examples = listOf(
                CodeExample(
                    caption = "Последняя цифра числа (в задаче число вводится: 4807)",
                    code = """
                        n = 4807
                        print(str(n)[-1])
                    """.trimIndent(),
                    result = "7",
                ),
                CodeExample(
                    caption = "Единицы в двоичной записи (число 13)",
                    code = """
                        n = 13
                        s = bin(n)[2:]
                        print(s.count("1"))
                    """.trimIndent(),
                    result = "3",
                ),
                CodeExample(
                    caption = "Замена и длина (строка 121212)",
                    code = """
                        s = "121212"
                        s = s.replace("12", "3")
                        print(len(s))
                    """.trimIndent(),
                    result = "3",
                ),
            ),
        ),
        SheetSection(
            number = 8,
            title = "Важные моменты",
            lead = "• Строки неизменяемы: символ нельзя заменить по индексу.\n• Индексация начинается с 0.\n• Правая граница среза не включается.\n• Результаты методов — новые строки.\n• Строку читают через input(), число — через int(input()).",
        ),
    ),
)

val AllCheatsheets: List<Cheatsheet> = listOf(
    FileReadingSheet,
    StringsSheet,
    PythonBasicsSheet,
    PythonConditionsSheet,
    PythonWhileSheet,
    PythonForSheet,
    PythonListsSheet,
    PythonFunctionsSheet,
    PythonRecursionSheet,
)
