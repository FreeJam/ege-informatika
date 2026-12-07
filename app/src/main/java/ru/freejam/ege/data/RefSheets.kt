package ru.freejam.ege.data

/**
 * Справочные шпаргалки по Python для вкладки «Шпаргалки».
 * Структура повторяет привычные памятки: короткие блоки с примерами и выводом.
 * Текст свой, каждый пример запускался и сверялся с выводом.
 */

// ---------------------------------------------------------------------------
// 1. Основы Python и числа
// ---------------------------------------------------------------------------
val PythonBasicsSheet = Cheatsheet(
    id = "py-basics",
    title = "Основы Python и числа",
    lead = "Стартовая памятка: вывод на экран, переменные и типы, арифметика, остаток и целое деление, системы счисления.",
    basicCode = """
        print("Привет!")      # вывод текста
        a = 10                # переменная
        print(a + 5)          # 15
        print(bin(a))         # двоичная запись
    """.trimIndent(),
    warning = "// отбрасывает дробную часть, % даёт остаток, ** — степень. Деление / всегда возвращает float, даже если числа делятся нацело.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Вывод на экран — print()",
            lead = "print() печатает значения через пробел. Параметр sep задаёт разделитель, end — что добавить в конце строки.",
            examples = listOf(
                CodeExample(
                    caption = "Числа, текст и несколько значений",
                    code = """
                        print(123)
                        print("Привет!")
                        print(1, 2, 3)
                    """.trimIndent(),
                    result = "123\nПривет!\n1 2 3",
                ),
                CodeExample(
                    caption = "Разделитель и конец строки",
                    code = """
                        print(1, 2, 3, sep="-")
                        print("Привет,", end=" ")
                        print("мир!")
                    """.trimIndent(),
                    result = "1-2-3\nПривет, мир!",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Переменные и типы данных",
            lead = "Основные типы: int (целое), float (вещественное), str (строка), bool (логическое True/False). Тип переменной показывает type().",
            examples = listOf(
                CodeExample(
                    caption = "Переменные разных типов",
                    code = """
                        a = 10
                        b = 25
                        name = "Артём"
                        print(a + b)
                        print(name)
                        print(a, b)
                    """.trimIndent(),
                    result = "35\nАртём\n10 25",
                ),
                CodeExample(
                    caption = "Деление даёт float, type() показывает тип",
                    code = """
                        a = 10
                        b = 4
                        print(a / b)
                        print(a // b)
                        print(type(a))
                        print(type(a / b))
                    """.trimIndent(),
                    result = "2.5\n2\n<class 'int'>\n<class 'float'>",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Арифметические операции",
            lead = "Плюс, минус и умножение работают как в математике. Отдельно запоминают деление /, целое деление //, остаток % и степень **.",
            examples = listOf(
                CodeExample(
                    caption = "Сложение, вычитание, умножение",
                    code = """
                        print(5 + 3)
                        print(7 - 2)
                        print(6 * 4)
                    """.trimIndent(),
                    result = "8\n5\n24",
                ),
                CodeExample(
                    caption = "Деление, целое деление, остаток и степень",
                    code = """
                        print(7 / 2)
                        print(7 // 2)
                        print(7 % 2)
                        print(2 ** 3)
                    """.trimIndent(),
                    result = "3.5\n3\n1\n8",
                ),
            ),
            rows = listOf(
                TaskCodeRow("Сложение", "5 + 3", "8"),
                TaskCodeRow("Вычитание", "7 - 2", "5"),
                TaskCodeRow("Умножение", "6 * 4", "24"),
                TaskCodeRow("Деление", "7 / 2", "3.5"),
                TaskCodeRow("Целое деление", "7 // 2", "3"),
                TaskCodeRow("Остаток от деления", "7 % 2", "1"),
                TaskCodeRow("Возведение в степень", "2 ** 3", "8"),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Полезные приёмы с цифрами",
            lead = "Остаток от деления на 10 даёт последнюю цифру, целое деление на 10 — число без последней цифры. Чётность проверяют остатком от деления на 2.",
            examples = listOf(
                CodeExample(
                    caption = "Последняя цифра и число без неё",
                    code = """
                        n = 4807
                        print(n % 10)
                        print(n // 10)
                    """.trimIndent(),
                    result = "7\n480",
                ),
                CodeExample(
                    caption = "Проверка чётности",
                    code = """
                        n = 4807
                        print(n % 2 == 0)
                        print(n % 2 == 1)
                    """.trimIndent(),
                    result = "False\nTrue",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Системы счисления: bin(), oct(), hex()",
            lead = "Функции возвращают строку с префиксом: 0b — двоичная, 0o — восьмеричная, 0x — шестнадцатеричная. Срез [2:] убирает префикс.",
            examples = listOf(
                CodeExample(
                    caption = "Запись числа в трёх системах",
                    code = """
                        n = 25
                        print(bin(n))
                        print(oct(n))
                        print(hex(n))
                    """.trimIndent(),
                    result = "0b11001\n0o31\n0x19",
                ),
                CodeExample(
                    caption = "Без префикса — только цифры",
                    code = """
                        n = 25
                        print(bin(n)[2:])
                        print(oct(n)[2:])
                        print(hex(n)[2:])
                    """.trimIndent(),
                    result = "11001\n31\n19",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Перевод в десятичную систему",
            lead = "int() со вторым аргументом читает строку в указанной системе счисления и возвращает обычное число.",
            examples = listOf(
                CodeExample(
                    caption = "Из двоичной, восьмеричной и шестнадцатеричной",
                    code = """
                        print(int("11001", 2))
                        print(int("31", 8))
                        print(int("19", 16))
                    """.trimIndent(),
                    result = "25\n25\n25",
                ),
            ),
        ),
        SheetSection(
            number = 7,
            title = "Примеры для ЕГЭ",
            lead = "Типовые подсчёты по записи числа в другой системе счисления.",
            examples = listOf(
                CodeExample(
                    caption = "Сколько единиц в двоичной записи числа 255",
                    code = """
                        n = 255
                        s = bin(n)[2:]
                        print(s)
                        print(s.count("1"))
                    """.trimIndent(),
                    result = "11111111\n8",
                ),
                CodeExample(
                    caption = "Сколько цифр f в шестнадцатеричной записи",
                    code = """
                        n = 16 ** 10 - 1
                        s = hex(n)[2:]
                        print(s)
                        print(s.count("f"))
                    """.trimIndent(),
                    result = "ffffffffff\n10",
                ),
            ),
        ),
        SheetSection(
            number = 8,
            title = "Что важно запомнить",
            lead = "• print() выводит значения через пробел.\n• / — вещественное деление, // — целое, % — остаток, ** — степень.\n• n % 10 — последняя цифра, n // 10 — без последней.\n• bin(), oct(), hex() дают строку с префиксом, [2:] его убирает.\n• int(s, основание) переводит строку в десятичное число.\n• Ввод: s = input() — строка, n = int(input()) — число.",
        ),
    ),
)

// ---------------------------------------------------------------------------
// 2. Условные операторы
// ---------------------------------------------------------------------------
val PythonConditionsSheet = Cheatsheet(
    id = "py-conditions",
    title = "Условные операторы",
    lead = "Ветвление в Python: if, if-else, if-elif-else, сравнения, логические связки и вложенные проверки.",
    basicCode = """
        if условие:
            # команды, если условие истинно
        else:
            # команды, если условие ложно
    """.trimIndent(),
    warning = "После условия обязательно двоеточие, а команды внутри блока пишутся с отступом (обычно 4 пробела). Отступ задаёт, какие строки относятся к ветке.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Конструкция if",
            lead = "Команды внутри if выполняются только тогда, когда условие истинно.",
            examples = listOf(
                CodeExample(
                    caption = "Число положительное",
                    code = """
                        a = 7
                        if a > 0:
                            print("Положительное")
                    """.trimIndent(),
                    result = "Положительное",
                ),
                CodeExample(
                    caption = "Условие не выполнилось — вывода нет",
                    code = """
                        a = -3
                        if a > 0:
                            print("Положительное")
                        print("Проверка закончена")
                    """.trimIndent(),
                    result = "Проверка закончена",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Конструкция if — else",
            lead = "else срабатывает, когда условие if оказалось ложным. Эти две ветки взаимоисключающие.",
            examples = listOf(
                CodeExample(
                    caption = "Чётное или нечётное",
                    code = """
                        a = 8
                        if a % 2 == 0:
                            print("Чётное")
                        else:
                            print("Нечётное")
                    """.trimIndent(),
                    result = "Чётное",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Конструкция if — elif — else",
            lead = "elif проверяется только если предыдущие условия ложны. Порядок веток важен: сработает первая подходящая.",
            examples = listOf(
                CodeExample(
                    caption = "Знак числа",
                    code = """
                        a = -5
                        if a > 0:
                            print("Положительное")
                        elif a < 0:
                            print("Отрицательное")
                        else:
                            print("Ноль")
                    """.trimIndent(),
                    result = "Отрицательное",
                ),
                CodeExample(
                    caption = "Ноль попадает в else",
                    code = """
                        a = 0
                        if a > 0:
                            print("Положительное")
                        elif a < 0:
                            print("Отрицательное")
                        else:
                            print("Ноль")
                    """.trimIndent(),
                    result = "Ноль",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Операторы сравнения",
            lead = "Сравнение возвращает True или False. В одном выражении можно писать двойное неравенство.",
            examples = listOf(
                CodeExample(
                    caption = "Результаты сравнений",
                    code = """
                        print(5 == 5)
                        print(5 != 4)
                        print(7 > 6)
                        print(3 < 2)
                        print(10 <= 10)
                    """.trimIndent(),
                    result = "True\nTrue\nTrue\nFalse\nTrue",
                ),
            ),
            rows = listOf(
                TaskCodeRow("Равно", "a == b"),
                TaskCodeRow("Не равно", "a != b"),
                TaskCodeRow("Больше", "a > b"),
                TaskCodeRow("Меньше", "a < b"),
                TaskCodeRow("Больше или равно", "a >= b"),
                TaskCodeRow("Меньше или равно", "a <= b"),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Логические операторы",
            lead = "and требует истинности обоих условий, or — хотя бы одного, not переворачивает значение.",
            examples = listOf(
                CodeExample(
                    caption = "and, or, not",
                    code = """
                        a = 15
                        print(a > 10 and a < 20)
                        print(a < 0 or a % 3 == 0)
                        print(not a > 0)
                        print(10 < a < 20)
                    """.trimIndent(),
                    result = "True\nTrue\nFalse\nTrue",
                ),
                CodeExample(
                    caption = "Короткая запись двойного неравенства",
                    code = """
                        a = 15
                        if 10 < a < 20:
                            print("Число от 11 до 19")
                    """.trimIndent(),
                    result = "Число от 11 до 19",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Вложенные условия",
            lead = "Одну проверку можно поместить внутрь другой. Каждый вложенный блок получает свой дополнительный отступ.",
            examples = listOf(
                CodeExample(
                    caption = "Сначала знак, потом чётность",
                    code = """
                        n = 12
                        if n > 0:
                            if n % 2 == 0:
                                print("Положительное чётное")
                            else:
                                print("Положительное нечётное")
                        else:
                            print("Неположительное число")
                    """.trimIndent(),
                    result = "Положительное чётное",
                ),
            ),
        ),
        SheetSection(
            number = 7,
            title = "Типичные проверки",
            lead = "Готовые условия, которые часто нужны в задачах.",
            examples = listOf(
                CodeExample(
                    caption = "Чётность, диапазон, делимость",
                    code = """
                        n = 14
                        if n % 2 == 0:
                            print("Чётное")
                        else:
                            print("Нечётное")
                        print(10 <= n <= 100)
                        print(n % 7 == 0 or n % 5 == 0)
                    """.trimIndent(),
                    result = "Чётное\nTrue\nTrue",
                ),
                CodeExample(
                    caption = "Знак числа одной строкой на ветку",
                    code = """
                        n = -5
                        if n > 0: print("+")
                        elif n < 0: print("-")
                        else: print("0")
                    """.trimIndent(),
                    result = "-",
                ),
            ),
        ),
        SheetSection(
            number = 8,
            title = "Кратко о порядке выполнения",
            lead = "1. Проверяется условие if.\n2. Если оно истинно — выполняется его блок, остальные ветки пропускаются.\n3. Если ложно — проверяется следующий elif.\n4. Если все условия ложны — выполняется else.",
        ),
    ),
)

// ---------------------------------------------------------------------------
// 3. Цикл while
// ---------------------------------------------------------------------------
val PythonWhileSheet = Cheatsheet(
    id = "py-while",
    title = "Цикл while",
    lead = "while повторяет блок команд, пока условие истинно. Его берут, когда число повторений заранее неизвестно.",
    basicCode = """
        while условие:
            # блок команд
    """.trimIndent(),
    warning = "Условие должно когда-нибудь стать ложным, иначе цикл никогда не закончится. Внутри обязательно меняйте переменную условия или используйте break.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Как работает цикл",
            lead = "Сначала проверяется условие. Если оно истинно, выполняется тело цикла, затем условие проверяется снова. Как только оно ложно — выход.",
            examples = listOf(
                CodeExample(
                    caption = "Простейший счётчик",
                    code = """
                        i = 1
                        while i <= 5:
                            print(i)
                            i += 1
                    """.trimIndent(),
                    result = "1\n2\n3\n4\n5",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Обратный отсчёт",
            lead = "Чтобы цикл шёл вниз, переменную уменьшают. Условие при этом проверяет нижнюю границу.",
            examples = listOf(
                CodeExample(
                    caption = "От 5 до 1",
                    code = """
                        i = 5
                        while i > 0:
                            print(i)
                            i -= 1
                    """.trimIndent(),
                    result = "5\n4\n3\n2\n1",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Накопление суммы",
            lead = "Перед циклом заводится переменная-накопитель, а внутри к ней прибавляется очередное значение.",
            examples = listOf(
                CodeExample(
                    caption = "Сумма чисел от 1 до 5",
                    code = """
                        n = 5
                        s = 0
                        i = 1
                        while i <= n:
                            s += i
                            i += 1
                        print(s)
                    """.trimIndent(),
                    result = "15",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Обработка цифр числа",
            lead = "Пока число больше нуля, берём последнюю цифру через % 10 и отбрасываем её через // 10.",
            examples = listOf(
                CodeExample(
                    caption = "Сумма цифр числа",
                    code = """
                        n = 12345
                        s = 0
                        while n > 0:
                            s += n % 10
                            n //= 10
                        print(s)
                    """.trimIndent(),
                    result = "15",
                ),
                CodeExample(
                    caption = "Количество цифр числа",
                    code = """
                        n = 12345
                        k = 0
                        while n > 0:
                            k += 1
                            n //= 10
                        print(k)
                    """.trimIndent(),
                    result = "5",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Оператор break",
            lead = "break полностью завершает цикл, даже если условие ещё истинно.",
            examples = listOf(
                CodeExample(
                    caption = "Остановка на числе 5",
                    code = """
                        i = 1
                        while i < 10:
                            if i == 5:
                                break
                            print(i)
                            i += 1
                    """.trimIndent(),
                    result = "1\n2\n3\n4",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Оператор continue",
            lead = "continue пропускает оставшуюся часть текущего шага и переходит к следующей проверке условия.",
            examples = listOf(
                CodeExample(
                    caption = "Пропуск числа 3",
                    code = """
                        i = 0
                        while i < 5:
                            i += 1
                            if i == 3:
                                continue
                            print(i)
                    """.trimIndent(),
                    result = "1\n2\n4\n5",
                ),
            ),
        ),
        SheetSection(
            number = 7,
            title = "Бесконечный цикл while True",
            lead = "Условие True всегда истинно, поэтому выход организуют через break внутри тела. Так удобно читать данные до особого значения.",
            examples = listOf(
                CodeExample(
                    caption = "Чтение до нуля (список заменяет ввод)",
                    code = """
                        data = [5, 3, -2, 0]
                        i = 0
                        while True:
                            n = data[i]
                            i += 1
                            if n == 0:
                                break
                            print(n)
                    """.trimIndent(),
                    result = "5\n3\n-2",
                ),
            ),
        ),
        SheetSection(
            number = 8,
            title = "Конструкция while — else",
            lead = "Блок else выполняется после нормального завершения цикла, но пропускается, если цикл прерван через break.",
            examples = listOf(
                CodeExample(
                    caption = "Цикл завершился сам",
                    code = """
                        i = 1
                        while i <= 3:
                            print(i)
                            i += 1
                        else:
                            print("Цикл завершён")
                    """.trimIndent(),
                    result = "1\n2\n3\nЦикл завершён",
                ),
                CodeExample(
                    caption = "Цикл прерван через break",
                    code = """
                        i = 1
                        while i <= 3:
                            if i == 3:
                                break
                            print(i)
                            i += 1
                        else:
                            print("Цикл завершён")
                    """.trimIndent(),
                    result = "1\n2",
                ),
            ),
        ),
        SheetSection(
            number = 9,
            title = "Поиск цифры в числе",
            lead = "Перебираем цифры справа налево и выходим из цикла, как только нашли нужную. else сработает, если цифры нет.",
            examples = listOf(
                CodeExample(
                    caption = "Цифра 7 есть",
                    code = """
                        n = 7421
                        while n > 0:
                            if n % 10 == 7:
                                print("YES")
                                break
                            n //= 10
                        else:
                            print("NO")
                    """.trimIndent(),
                    result = "YES",
                ),
                CodeExample(
                    caption = "Цифры 7 нет",
                    code = """
                        n = 12345
                        while n > 0:
                            if n % 10 == 7:
                                print("YES")
                                break
                            n //= 10
                        else:
                            print("NO")
                    """.trimIndent(),
                    result = "NO",
                ),
            ),
        ),
        SheetSection(
            number = 10,
            title = "Шпаргалка",
            lead = "Что писать в типовых местах цикла.",
            rows = listOf(
                TaskCodeRow("Запустить цикл", "while условие:"),
                TaskCodeRow("Увеличить счётчик", "i += 1"),
                TaskCodeRow("Уменьшить счётчик", "i -= 1"),
                TaskCodeRow("Последняя цифра числа", "n % 10"),
                TaskCodeRow("Удалить последнюю цифру", "n //= 10"),
                TaskCodeRow("Читать до нуля", "while True: ... if n == 0: break"),
                TaskCodeRow("Выйти из цикла", "break"),
                TaskCodeRow("Перейти к следующему шагу", "continue"),
                TaskCodeRow("Действия после цикла без break", "while ... else:"),
            ),
        ),
    ),
)

// ---------------------------------------------------------------------------
// 4. Цикл for
// ---------------------------------------------------------------------------
val PythonForSheet = Cheatsheet(
    id = "py-for",
    title = "Цикл for",
    lead = "for перебирает элементы последовательности: числа из range(), символы строки, элементы списка. Удобен, когда число повторений известно или нужно обойти коллекцию.",
    basicCode = """
        for переменная in последовательность:
            # блок команд
    """.trimIndent(),
    warning = "range(начало, конец, шаг) не включает правую границу. Шаг может быть отрицательным — тогда начало должно быть больше конца.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Функция range()",
            lead = "range(n) даёт числа от 0 до n-1. С двумя аргументами задаётся начало и конец, с тремя — ещё и шаг.",
            examples = listOf(
                CodeExample(
                    caption = "range(1, 6) — числа 1..5",
                    code = """
                        for i in range(1, 6):
                            print(i)
                    """.trimIndent(),
                    result = "1\n2\n3\n4\n5",
                ),
                CodeExample(
                    caption = "range(5) — числа 0..4",
                    code = """
                        for i in range(5):
                            print(i)
                    """.trimIndent(),
                    result = "0\n1\n2\n3\n4",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "range() с началом и шагом",
            lead = "Третий аргумент задаёт, на сколько меняется переменная на каждом шаге.",
            examples = listOf(
                CodeExample(
                    caption = "Шаг 2 вперёд",
                    code = """
                        for i in range(1, 10, 2):
                            print(i)
                    """.trimIndent(),
                    result = "1\n3\n5\n7\n9",
                ),
                CodeExample(
                    caption = "Шаг -2 назад",
                    code = """
                        for i in range(10, 0, -2):
                            print(i)
                    """.trimIndent(),
                    result = "10\n8\n6\n4\n2",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Перебор строки",
            lead = "Строка тоже последовательность: цикл по очереди отдаёт её символы.",
            examples = listOf(
                CodeExample(
                    caption = "Буквы слова по одной",
                    code = """
                        s = "PYTHON"
                        for c in s:
                            print(c)
                    """.trimIndent(),
                    result = "P\nY\nT\nH\nO\nN",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Перебор списка",
            lead = "Цикл for x in a последовательно берёт каждый элемент списка.",
            examples = listOf(
                CodeExample(
                    caption = "Элементы списка",
                    code = """
                        a = [10, 20, 30]
                        for x in a:
                            print(x)
                    """.trimIndent(),
                    result = "10\n20\n30",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Накопление и подсчёт",
            lead = "Внутри цикла можно складывать значения в сумму s или увеличивать счётчик k при выполнении условия.",
            examples = listOf(
                CodeExample(
                    caption = "Сумма чисел от 1 до 100",
                    code = """
                        s = 0
                        for i in range(1, 101):
                            s += i
                        print(s)
                    """.trimIndent(),
                    result = "5050",
                ),
                CodeExample(
                    caption = "Сколько чисел делятся на 7",
                    code = """
                        k = 0
                        for i in range(1, 101):
                            if i % 7 == 0:
                                k += 1
                        print(k)
                    """.trimIndent(),
                    result = "14",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Оператор break",
            lead = "break досрочно завершает весь цикл — оставшиеся элементы не перебираются.",
            examples = listOf(
                CodeExample(
                    caption = "Остановка на 5",
                    code = """
                        for i in range(1, 10):
                            if i == 5:
                                break
                            print(i)
                    """.trimIndent(),
                    result = "1\n2\n3\n4",
                ),
            ),
        ),
        SheetSection(
            number = 7,
            title = "Оператор continue",
            lead = "continue пропускает остаток текущего шага, но цикл продолжает работу со следующего элемента.",
            examples = listOf(
                CodeExample(
                    caption = "Пропуск тройки",
                    code = """
                        for i in range(1, 6):
                            if i == 3:
                                continue
                            print(i)
                    """.trimIndent(),
                    result = "1\n2\n4\n5",
                ),
            ),
        ),
        SheetSection(
            number = 8,
            title = "Конструкция for — else",
            lead = "else после цикла выполняется, только если цикл ни разу не прервали через break.",
            examples = listOf(
                CodeExample(
                    caption = "Цикл дошёл до конца",
                    code = """
                        for i in range(3):
                            print(i)
                        else:
                            print("Цикл завершён")
                    """.trimIndent(),
                    result = "0\n1\n2\nЦикл завершён",
                ),
                CodeExample(
                    caption = "Был break — else пропущен",
                    code = """
                        for i in range(5):
                            if i == 3:
                                break
                            print(i)
                        else:
                            print("Цикл завершён")
                    """.trimIndent(),
                    result = "0\n1\n2",
                ),
            ),
        ),
        SheetSection(
            number = 9,
            title = "Вложенные циклы",
            lead = "Внешний цикл запускает внутренний целиком. Число повторений тела — произведение длин циклов.",
            examples = listOf(
                CodeExample(
                    caption = "Все пары индексов",
                    code = """
                        for i in range(3):
                            for j in range(2):
                                print(i, j)
                    """.trimIndent(),
                    result = "0 0\n0 1\n1 0\n1 1\n2 0\n2 1",
                ),
            ),
        ),
        SheetSection(
            number = 10,
            title = "Шпаргалка",
            lead = "Частые записи range() и приёмы обхода.",
            rows = listOf(
                TaskCodeRow("0, 1, ..., n-1", "range(n)"),
                TaskCodeRow("От a до b-1", "range(a, b)"),
                TaskCodeRow("От a до b-1 с шагом h", "range(a, b, h)"),
                TaskCodeRow("В обратном порядке", "range(10, 0, -1)"),
                TaskCodeRow("Сумма чисел", "s += x"),
                TaskCodeRow("Счётчик", "k += 1"),
                TaskCodeRow("Досрочный выход", "break"),
                TaskCodeRow("Пропустить шаг", "continue"),
                TaskCodeRow("Перебор строки", "for c in s:"),
                TaskCodeRow("Перебор списка", "for x in a:"),
            ),
        ),
    ),
)

// ---------------------------------------------------------------------------
// 5. Списки в Python
// ---------------------------------------------------------------------------
val PythonListsSheet = Cheatsheet(
    id = "py-lists",
    title = "Списки в Python",
    lead = "Список (list) хранит много значений по порядку. Элементы нумеруются с нуля, список можно менять: добавлять, удалять и сортировать элементы.",
    basicCode = """
        a = [10, 20, 30]   # создать список
        print(a[0])        # первый элемент
        a.append(40)       # добавить в конец
        print(len(a))      # длина списка
    """.trimIndent(),
    warning = "b = a не копирует список, а даёт второе имя для того же объекта. Чтобы получить независимую копию, пишите b = a.copy() или b = a[:].",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Создание списка и индексы",
            lead = "Элементы записываются в квадратных скобках через запятую. Индекс 0 — первый, -1 — последний.",
            examples = listOf(
                CodeExample(
                    caption = "Положительные и отрицательные индексы",
                    code = """
                        a = [10, 20, 30, 40, 50]
                        print(a[0])
                        print(a[2])
                        print(a[-1])
                        print(a[-2])
                    """.trimIndent(),
                    result = "10\n30\n50\n40",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Длина и проверка наличия",
            lead = "len() возвращает количество элементов, оператор in проверяет, есть ли значение в списке.",
            examples = listOf(
                CodeExample(
                    caption = "len() и in",
                    code = """
                        a = [10, 20, 30]
                        print(len(a))
                        print(20 in a)
                        print(60 in a)
                    """.trimIndent(),
                    result = "3\nTrue\nFalse",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Срезы списков",
            lead = "Срез a[начало:конец:шаг] возвращает новый список. Правая граница не включается, шаг по умолчанию равен 1.",
            examples = listOf(
                CodeExample(
                    caption = "Разные срезы одного списка",
                    code = """
                        a = [10, 20, 30, 40, 50]
                        print(a[1:3])
                        print(a[:2])
                        print(a[3:])
                        print(a[::2])
                        print(a[::-1])
                    """.trimIndent(),
                    result = "[20, 30]\n[10, 20]\n[40, 50]\n[10, 30, 50]\n[50, 40, 30, 20, 10]",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Копирование списка",
            lead = "Присваивание создаёт второе имя, а не копию. Независимую копию дают copy() или срез [:].",
            examples = listOf(
                CodeExample(
                    caption = "b = a — изменения видны в обоих именах",
                    code = """
                        a = [10, 20, 30]
                        b = a
                        b.append(40)
                        print(a)
                        print(b)
                    """.trimIndent(),
                    result = "[10, 20, 30, 40]\n[10, 20, 30, 40]",
                ),
                CodeExample(
                    caption = "copy() — отдельный список",
                    code = """
                        a = [10, 20, 30]
                        c = a.copy()
                        c.append(40)
                        print(a)
                        print(c)
                    """.trimIndent(),
                    result = "[10, 20, 30]\n[10, 20, 30, 40]",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Добавление элементов",
            lead = "append() добавляет в конец, insert() вставляет по индексу, extend() дописывает все элементы другого списка.",
            examples = listOf(
                CodeExample(
                    caption = "append, insert, extend",
                    code = """
                        a = [10, 20, 30]
                        a.append(40)
                        print(a)
                        a.insert(1, 15)
                        print(a)
                        a.extend([50, 60])
                        print(a)
                    """.trimIndent(),
                    result = "[10, 20, 30, 40]\n[10, 15, 20, 30, 40]\n[10, 15, 20, 30, 40, 50, 60]",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Удаление элементов",
            lead = "remove() удаляет первое вхождение по значению, pop() — по индексу и возвращает элемент, del убирает по индексу, clear() очищает список.",
            examples = listOf(
                CodeExample(
                    caption = "remove и del",
                    code = """
                        a = [10, 20, 30, 20]
                        a.remove(20)
                        print(a)
                        del a[0]
                        print(a)
                    """.trimIndent(),
                    result = "[10, 30, 20]\n[30, 20]",
                ),
                CodeExample(
                    caption = "pop возвращает удалённый элемент",
                    code = """
                        a = [10, 20, 30]
                        x = a.pop()
                        print(x)
                        print(a)
                        print(a.pop(0))
                        print(a)
                    """.trimIndent(),
                    result = "30\n[10, 20]\n10\n[20]",
                ),
            ),
        ),
        SheetSection(
            number = 7,
            title = "Сортировка списка",
            lead = "sort() сортирует сам список, sorted() возвращает новый отсортированный список. reverse=True включает обратный порядок.",
            examples = listOf(
                CodeExample(
                    caption = "sort() и sort(reverse=True)",
                    code = """
                        a = [5, 2, 8, 1, 4]
                        a.sort()
                        print(a)
                        a.sort(reverse=True)
                        print(a)
                    """.trimIndent(),
                    result = "[1, 2, 4, 5, 8]\n[8, 5, 4, 2, 1]",
                ),
                CodeExample(
                    caption = "sorted() не меняет исходный список",
                    code = """
                        b = [3, 1, 2]
                        c = sorted(b)
                        print(b)
                        print(c)
                    """.trimIndent(),
                    result = "[3, 1, 2]\n[1, 2, 3]",
                ),
            ),
        ),
        SheetSection(
            number = 8,
            title = "Полезные функции",
            lead = "Готовые функции для суммы, минимума, максимума и поиска по списку.",
            examples = listOf(
                CodeExample(
                    caption = "sum, min, max, len, count, index",
                    code = """
                        a = [5, 2, 8, 2, 10]
                        print(sum(a), min(a), max(a), len(a))
                        print(a.count(2))
                        print(a.index(8))
                    """.trimIndent(),
                    result = "27 2 10 5\n2\n2",
                ),
            ),
        ),
        SheetSection(
            number = 9,
            title = "Генераторы списков",
            lead = "Генератор создаёт список одной строкой: [выражение for x in последовательность if условие]. Условие необязательно.",
            examples = listOf(
                CodeExample(
                    caption = "Квадраты чисел",
                    code = """
                        a = [i * i for i in range(1, 6)]
                        print(a)
                    """.trimIndent(),
                    result = "[1, 4, 9, 16, 25]",
                ),
                CodeExample(
                    caption = "Фильтр, тернарное выражение и два цикла",
                    code = """
                        a = [x for x in range(1, 11) if x % 2 == 0]
                        print(a)
                        b = [x if x > 0 else 0 for x in [-3, -2, 0, 2, 7]]
                        print(b)
                        c = [i * j for i in range(1, 4) for j in range(1, 3)]
                        print(c)
                    """.trimIndent(),
                    result = "[2, 4, 6, 8, 10]\n[0, 0, 0, 2, 7]\n[1, 2, 2, 4, 3, 6]",
                ),
            ),
        ),
        SheetSection(
            number = 10,
            title = "Список из строки и из ввода",
            lead = "list() разбивает строку на символы, split() — на части по пробелам, map(int, ...) превращает части в числа.",
            examples = listOf(
                CodeExample(
                    caption = "Строка, split и список чисел",
                    code = """
                        a = "Python"
                        print(list(a))
                        s = "10 20 30 40"
                        print(s.split())
                        print(list(map(int, s.split())))
                    """.trimIndent(),
                    result = "['P', 'y', 't', 'h', 'o', 'n']\n['10', '20', '30', '40']\n[10, 20, 30, 40]",
                ),
            ),
        ),
        SheetSection(
            number = 11,
            title = "Шпаргалка",
            lead = "Самые частые операции со списком.",
            rows = listOf(
                TaskCodeRow("Создать список", "a = [10, 20, 30]"),
                TaskCodeRow("Первый элемент", "a[0]"),
                TaskCodeRow("Последний элемент", "a[-1]"),
                TaskCodeRow("Срез", "a[1:4]"),
                TaskCodeRow("Перевёрнутый список", "a[::-1]"),
                TaskCodeRow("Длина", "len(a)"),
                TaskCodeRow("Добавить в конец", "a.append(x)"),
                TaskCodeRow("Вставить по индексу", "a.insert(i, x)"),
                TaskCodeRow("Удалить по значению", "a.remove(x)"),
                TaskCodeRow("Удалить последний", "a.pop()"),
                TaskCodeRow("Сортировка", "a.sort()"),
                TaskCodeRow("Сумма, минимум, максимум", "sum(a), min(a), max(a)"),
                TaskCodeRow("Копия списка", "a.copy()"),
                TaskCodeRow("Генератор", "[x * 2 for x in a]"),
            ),
        ),
    ),
)

// ---------------------------------------------------------------------------
// 6. Функции (def)
// ---------------------------------------------------------------------------
val PythonFunctionsSheet = Cheatsheet(
    id = "py-functions",
    title = "Функции (def)",
    lead = "Функция — именованный блок кода, который можно вызвать много раз. Она принимает аргументы и может вернуть результат через return.",
    basicCode = """
        def имя(параметры):
            # тело функции
            return результат

        print(имя(значения))
    """.trimIndent(),
    warning = "Объявление функции само по себе ничего не выполняет — нужен вызов. Функция без return возвращает None, а return сразу завершает её работу.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Что такое функция",
            lead = "def создаёт функцию, а её имя с круглыми скобками вызывает её на выполнение.",
            examples = listOf(
                CodeExample(
                    caption = "Объявление и два вызова",
                    code = """
                        def hello():
                            print("Привет!")

                        hello()
                        hello()
                    """.trimIndent(),
                    result = "Привет!\nПривет!",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Функция с параметром",
            lead = "Параметр — переменная в объявлении, аргумент — конкретное значение при вызове.",
            examples = listOf(
                CodeExample(
                    caption = "Одно имя при разных вызовах",
                    code = """
                        def hello(name):
                            print("Привет,", name)

                        hello("Артём")
                        hello("Маша")
                    """.trimIndent(),
                    result = "Привет, Артём\nПривет, Маша",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Несколько параметров",
            lead = "Параметры перечисляются через запятую, аргументы передаются в том же порядке.",
            examples = listOf(
                CodeExample(
                    caption = "Два числа",
                    code = """
                        def suma(a, b):
                            print(a + b)

                        suma(5, 10)
                        suma(20, 30)
                    """.trimIndent(),
                    result = "15\n50",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Возвращение значения — return",
            lead = "return отдаёт результат наружу. Его можно сохранить в переменную или сразу напечатать.",
            examples = listOf(
                CodeExample(
                    caption = "Результат сохраняется в переменную",
                    code = """
                        def suma(a, b):
                            return a + b

                        x = suma(5, 10)
                        print(x)
                    """.trimIndent(),
                    result = "15",
                ),
                CodeExample(
                    caption = "print() внутри функции и return",
                    code = """
                        def show(a, b):
                            print(a + b)

                        x = show(5, 10)
                        print(x)
                    """.trimIndent(),
                    result = "15\nNone",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "return завершает функцию",
            lead = "После выполнения return остальные команды функции не выполняются. Несколько return удобно ставить в разные ветки.",
            examples = listOf(
                CodeExample(
                    caption = "Три варианта ответа",
                    code = """
                        def check(x):
                            if x > 0:
                                return "Положительное"
                            if x < 0:
                                return "Отрицательное"
                            return "Ноль"

                        print(check(5))
                        print(check(-3))
                        print(check(0))
                    """.trimIndent(),
                    result = "Положительное\nОтрицательное\nНоль",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Функции с условиями",
            lead = "Внутри функции работают if, elif и else: функция может выбирать результат по условию.",
            examples = listOf(
                CodeExample(
                    caption = "Максимум из двух чисел",
                    code = """
                        def maximum(a, b):
                            if a > b:
                                return a
                            else:
                                return b

                        print(maximum(10, 20))
                        print(maximum(50, 30))
                    """.trimIndent(),
                    result = "20\n50",
                ),
                CodeExample(
                    caption = "Проверка чётности",
                    code = """
                        def is_even(x):
                            return x % 2 == 0

                        print(is_even(10))
                        print(is_even(7))
                    """.trimIndent(),
                    result = "True\nFalse",
                ),
            ),
        ),
        SheetSection(
            number = 7,
            title = "Функции с циклами",
            lead = "Внутри функции можно накапливать сумму или считать цифры в цикле.",
            examples = listOf(
                CodeExample(
                    caption = "Сумма 1..n и количество цифр",
                    code = """
                        def summa(n):
                            s = 0
                            for i in range(1, n + 1):
                                s += i
                            return s

                        def digits(n):
                            k = 0
                            while n > 0:
                                k += 1
                                n //= 10
                            return k

                        print(summa(5))
                        print(digits(12345))
                    """.trimIndent(),
                    result = "15\n5",
                ),
            ),
        ),
        SheetSection(
            number = 8,
            title = "Функции со списками",
            lead = "Список можно передать в функцию и вернуть из неё новый список.",
            examples = listOf(
                CodeExample(
                    caption = "Подсчёт чётных и список квадратов",
                    code = """
                        def count_even(a):
                            k = 0
                            for x in a:
                                if x % 2 == 0:
                                    k += 1
                            return k

                        def squares(a):
                            return [x * x for x in a]

                        a = [1, 2, 3, 4, 5, 6]
                        print(count_even(a))
                        print(squares(a))
                    """.trimIndent(),
                    result = "3\n[1, 4, 9, 16, 25, 36]",
                ),
            ),
        ),
        SheetSection(
            number = 9,
            title = "Возвращение нескольких значений",
            lead = "Через запятую return возвращает кортеж. Его можно распаковать в несколько переменных.",
            examples = listOf(
                CodeExample(
                    caption = "Сумма и произведение",
                    code = """
                        def calc(a, b):
                            return a + b, a * b

                        x, y = calc(3, 5)
                        print(x)
                        print(y)
                        print(calc(3, 5))
                    """.trimIndent(),
                    result = "8\n15\n(8, 15)",
                ),
            ),
        ),
        SheetSection(
            number = 10,
            title = "Функция вызывает другую функцию",
            lead = "Результат одной функции можно сразу передать в другую — так большая задача делится на маленькие.",
            examples = listOf(
                CodeExample(
                    caption = "Сумма квадратов",
                    code = """
                        def square(x):
                            return x * x

                        def sum_squares(a, b):
                            return square(a) + square(b)

                        print(sum_squares(3, 4))
                    """.trimIndent(),
                    result = "25",
                ),
            ),
        ),
        SheetSection(
            number = 11,
            title = "Шпаргалка",
            lead = "Как объявить функцию и что писать внутри.",
            rows = listOf(
                TaskCodeRow("Без параметров", "def f():"),
                TaskCodeRow("С одним параметром", "def f(a):"),
                TaskCodeRow("С двумя параметрами", "def f(a, b):"),
                TaskCodeRow("Вызов функции", "f(10)"),
                TaskCodeRow("Вернуть значение", "return x"),
                TaskCodeRow("Вернуть два значения", "return a, b"),
                TaskCodeRow("Нет return — результат None", "x = f()"),
                TaskCodeRow("Функция с циклом", "def f(n):  →  for i in range(n):"),
            ),
        ),
        SheetSection(
            number = 12,
            title = "Что важно запомнить",
            lead = "• Объявление функции ничего не выполняет, нужен вызов.\n• Параметр — имя в объявлении, аргумент — значение при вызове.\n• print() печатает, return возвращает результат.\n• После return функция сразу завершается.\n• Без return функция возвращает None.\n• Внутри функции можно использовать условия, циклы и списки.",
        ),
    ),
)

// ---------------------------------------------------------------------------
// 7. Рекурсия
// ---------------------------------------------------------------------------
val PythonRecursionSheet = Cheatsheet(
    id = "py-recursion",
    title = "Рекурсия",
    lead = "Рекурсия — приём, при котором функция вызывает саму себя с более простым аргументом. Обязательна база — условие, при котором вызовы прекращаются.",
    basicCode = """
        def f(n):
            if n == 0:      # условие остановки
                return
            f(n - 1)        # шаг рекурсии
    """.trimIndent(),
    warning = "Без условия остановки рекурсия уйдёт в бесконечную вложенность и программа упадёт с ошибкой RecursionError. Каждый вызов должен приближать аргумент к базе.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Что такое рекурсия",
            lead = "Функция печатает число и вызывает себя с меньшим аргументом, пока не дойдёт до единицы.",
            examples = listOf(
                CodeExample(
                    caption = "Печать от n вниз",
                    code = """
                        def f(n):
                            print(n)
                            if n > 1:
                                f(n - 1)

                        f(5)
                    """.trimIndent(),
                    result = "5\n4\n3\n2\n1",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Условие остановки",
            lead = "База задаётся через if и return. Когда аргумент дошёл до базы, новый вызов не делается.",
            examples = listOf(
                CodeExample(
                    caption = "Остановка на нуле",
                    code = """
                        def f(n):
                            if n == 0:
                                return
                            print(n)
                            f(n - 1)

                        f(5)
                    """.trimIndent(),
                    result = "5\n4\n3\n2\n1",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Порядок вывода",
            lead = "Результат зависит от места рекурсивного вызова: print() до него печатает при спуске, после него — при возврате.",
            examples = listOf(
                CodeExample(
                    caption = "print() до рекурсии",
                    code = """
                        def f(n):
                            if n == 0:
                                return
                            print(n)
                            f(n - 1)

                        f(3)
                    """.trimIndent(),
                    result = "3\n2\n1",
                ),
                CodeExample(
                    caption = "print() после рекурсии",
                    code = """
                        def f(n):
                            if n == 0:
                                return
                            f(n - 1)
                            print(n)

                        f(3)
                    """.trimIndent(),
                    result = "1\n2\n3",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Рекурсия с return",
            lead = "Функция может возвращать результат: к ответу для меньшего аргумента добавляется текущее значение.",
            examples = listOf(
                CodeExample(
                    caption = "Сумма чисел от 1 до n",
                    code = """
                        def summa(n):
                            if n == 0:
                                return 0
                            return n + summa(n - 1)

                        print(summa(5))
                    """.trimIndent(),
                    result = "15",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Факториал",
            lead = "Факториал n — произведение чисел от 1 до n. База: факториал нуля равен 1.",
            examples = listOf(
                CodeExample(
                    caption = "5! = 120",
                    code = """
                        def fact(n):
                            if n == 0:
                                return 1
                            return n * fact(n - 1)

                        print(fact(5))
                    """.trimIndent(),
                    result = "120",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Числа Фибоначчи",
            lead = "Каждое следующее число равно сумме двух предыдущих. База: fib(0) = 0, fib(1) = 1.",
            examples = listOf(
                CodeExample(
                    caption = "Шестое число Фибоначчи",
                    code = """
                        def fib(n):
                            if n <= 1:
                                return n
                            return fib(n - 1) + fib(n - 2)

                        print(fib(6))
                    """.trimIndent(),
                    result = "8",
                ),
            ),
        ),
        SheetSection(
            number = 7,
            title = "Сумма цифр числа",
            lead = "Последняя цифра прибавляется к сумме цифр оставшейся части числа. База — однозначное число.",
            examples = listOf(
                CodeExample(
                    caption = "Сумма цифр 507",
                    code = """
                        def summa(n):
                            if n < 10:
                                return n
                            return n % 10 + summa(n // 10)

                        print(summa(507))
                    """.trimIndent(),
                    result = "12",
                ),
            ),
        ),
        SheetSection(
            number = 8,
            title = "Количество цифр числа",
            lead = "К одной цифре добавляем количество цифр числа без последней цифры.",
            examples = listOf(
                CodeExample(
                    caption = "Пять цифр у числа 12345",
                    code = """
                        def digits(n):
                            if n < 10:
                                return 1
                            return 1 + digits(n // 10)

                        print(digits(12345))
                    """.trimIndent(),
                    result = "5",
                ),
            ),
        ),
        SheetSection(
            number = 9,
            title = "Ветвление вызовов",
            lead = "Функция может вызывать себя несколько раз. Тогда один вызов порождает целое дерево вызовов.",
            examples = listOf(
                CodeExample(
                    caption = "Два рекурсивных вызова",
                    code = """
                        def f(n):
                            if n == 0:
                                return
                            print(n)
                            f(n - 1)
                            f(n - 1)

                        f(2)
                    """.trimIndent(),
                    result = "2\n1\n1",
                ),
            ),
        ),
        SheetSection(
            number = 10,
            title = "Шпаргалка и главное",
            lead = "• Рекурсивная функция вызывает саму себя.\n• Обязательна база — условие остановки.\n• Аргумент каждого вызова должен приближаться к базе.\n• Порядок print() до и после вызова даёт разный вывод.\n• Рекурсия может возвращать результат через return.\n• Ветвление вызовов строит дерево и работает медленнее.",
            rows = listOf(
                TaskCodeRow("База рекурсии", "if n == 0: return"),
                TaskCodeRow("Шаг рекурсии", "f(n - 1)"),
                TaskCodeRow("Сумма 1..n", "return n + summa(n - 1)"),
                TaskCodeRow("Факториал", "return n * fact(n - 1)"),
                TaskCodeRow("Фибоначчи", "return fib(n - 1) + fib(n - 2)"),
                TaskCodeRow("Последняя цифра", "n % 10"),
                TaskCodeRow("Число без последней цифры", "n // 10"),
            ),
        ),
    ),
)