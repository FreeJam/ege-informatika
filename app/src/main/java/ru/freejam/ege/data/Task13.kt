package ru.freejam.ege.data

/**
 * Task 13 (IP addresses and masks) — shown in the Tasks tab when the task is opened.
 * Structure follows the usual "theory → library → examples" layout. All examples and wording are our own;
 * every snippet was executed and its result was cross-checked with manual bit arithmetic.
 */
val Task13Sheet = Cheatsheet(
    id = "task-13",
    title = "Задание 13. IP-адреса и маски",
    lead = "Адрес сети находят побитовым И адреса узла и маски. Единицы маски оставляют часть адреса, относящую к сети; нули — часть, относящуюся к узлу.",
    basicCode = """
        from ipaddress import *
        net = ip_network('адрес узла/маска', 0)
        print(net.network_address)     # адрес сети
    """.trimIndent(),
    warning = "Маска — это единицы в начале и нули в конце. Каждое число переводите в восемь двоичных разрядов: нули слева обязательны.",
    sections = listOf(
        SheetSection(
            number = 1,
            title = "Перевод в двоичную запись",
            lead = "Каждый байт (число от 0 до 255) записывают ровно восемью двоичными цифрами.",
            examples = listOf(
                CodeExample(
                    caption = "Четыре байта адреса",
                    code = """
                        for x in [192, 168, 5, 77]:
                            print(f'{x:08b}')
                    """.trimIndent(),
                    result = "11000000\n10101000\n00000101\n01001101",
                ),
            ),
        ),
        SheetSection(
            number = 2,
            title = "Адрес сети: побитовое И",
            lead = "Биты адреса сети получаются из адреса узла там, где в маске стоят единицы; остальные биты обнуляются.",
            examples = listOf(
                CodeExample(
                    caption = "Через библиотеку",
                    code = """
                        from ipaddress import *
                        net = ip_network('192.168.5.77/255.255.192.0', 0)
                        print(net.network_address)
                        print(net.num_addresses)
                    """.trimIndent(),
                    result = "192.168.0.0\n16384",
                ),
                CodeExample(
                    caption = "Побайтово, вручную",
                    code = """
                        ip = [192, 168, 5, 77]
                        mask = [255, 255, 192, 0]
                        print(".".join(str(a & b) for a, b in zip(ip, mask)))
                    """.trimIndent(),
                    result = "192.168.0.0",
                ),
            ),
        ),
        SheetSection(
            number = 3,
            title = "Маска и число адресов",
            lead = "Если длина маски N (в виде /N), в сети 2 в степени (32 − N) адресов.",
            examples = listOf(
                CodeExample(
                    caption = "Сеть /26",
                    code = """
                        from ipaddress import *
                        net = ip_network('10.0.0.0/26')
                        print(net.num_addresses)
                        print(net.netmask)
                    """.trimIndent(),
                    result = "64\n255.255.255.192",
                ),
            ),
        ),
        SheetSection(
            number = 4,
            title = "Адрес сети, узлы и широковещание",
            lead = "Сеть можно обращать как список: net[0] — адрес сети, net[-1] — широковещательный адрес, между ними — узлы.",
            examples = listOf(
                CodeExample(
                    caption = "Ключевые адреса сети",
                    code = """
                        from ipaddress import *
                        net = ip_network('1.2.3.4/26', 0)
                        print(net)
                        print(net[0])
                        print(net[-1])
                        print(net.netmask)
                        print(net.num_addresses)
                        print(net.num_addresses - 2)
                    """.trimIndent(),
                    result = "1.2.3.0/26\n1.2.3.0\n1.2.3.63\n255.255.255.192\n64\n62",
                ),
                CodeExample(
                    caption = "Только узлы (без адреса сети и широковещания)",
                    code = """
                        from ipaddress import *
                        net = ip_network('1.2.3.4/29', 0)
                        for ip in net.hosts():
                            print(ip)
                    """.trimIndent(),
                    result = "1.2.3.1\n1.2.3.2\n1.2.3.3\n1.2.3.4\n1.2.3.5\n1.2.3.6",
                ),
                CodeExample(
                    caption = "Все адреса сети в двоичном виде",
                    code = """
                        from ipaddress import *
                        net = ip_network('1.2.3.4/30', 0)
                        for ip in net:
                            print(f'{int(ip):032b}')
                    """.trimIndent(),
                    result = "00000001000000100000001100000100\n00000001000000100000001100000101\n00000001000000100000001100000110\n00000001000000100000001100000111",
                ),
            ),
        ),
        SheetSection(
            number = 5,
            title = "Проверка принадлежности адреса",
            lead = "Адрес принадлежит сети, если он строго между net[0] и net[-1]. Совпадение с крайними значениями — это адрес сети или широковещательный адрес.",
            examples = listOf(
                CodeExample(
                    caption = "Сеть 1.2.3.0/26: четыре адреса для проверки",
                    code = """
                        from ipaddress import *
                        net = ip_network('1.2.3.4/26', 0)
                        for a in ['1.2.3.0', '1.2.3.63', '1.2.3.4', '1.2.3.64']:
                            ip = ip_address(a)
                            if ip == net[0]:
                                print(a, 'адрес сети')
                            elif ip == net[-1]:
                                print(a, 'широковещательный')
                            elif net[0] < ip < net[-1]:
                                print(a, 'узел')
                            else:
                                print(a, 'не в сети')
                    """.trimIndent(),
                    result = "1.2.3.0 адрес сети\n1.2.3.63 широковещательный\n1.2.3.4 узел\n1.2.3.64 не в сети",
                ),
            ),
        ),
        SheetSection(
            number = 6,
            title = "Полезные приёмы библиотеки ipaddress",
            lead = "Короткая памятка по строкам кода.",
            rows = listOf(
                TaskCodeRow("Создать адрес узла", "ad = ip_address('10.0.0.5')", "print(ad) → 10.0.0.5"),
                TaskCodeRow("Создать сеть", "net = ip_network('10.0.0.0/30')", "print(net) → 10.0.0.0/30"),
                TaskCodeRow("Адрес сети", "net.network_address", "→ 10.0.0.0"),
                TaskCodeRow("Число адресов в сети", "net.num_addresses", "→ 4"),
                TaskCodeRow("Маска в виде адреса", "net.netmask", "→ 255.255.255.252"),
                TaskCodeRow("Перебор адресов сети", "for ip in net:", "10.0.0.0, 10.0.0.1, 10.0.0.2, 10.0.0.3"),
                TaskCodeRow("Перебор масок", "for mask in range(33):", "маски /0 … /32"),
                TaskCodeRow("Сеть для узла с маской mask", "net = ip_network(f'10.0.0.5/{mask}', 0)", "0 — не выдавать ошибку, если адрес узла не адрес сети"),
                TaskCodeRow("Двоичная запись адреса", "f'{int(ip):032b}'", "10.0.0.5 → 00001010000000000000000000000101"),
            ),
        ),
        SheetSection(
            number = 7,
            title = "Пример 1: подсчёт адресов по условию",
            lead = "Условие: сеть задана адресом 10.20.30.40 и маской 255.255.255.240. Сколько в ней адресов, у которых в двоичной записи количество единиц делится на 3?",
            examples = listOf(
                CodeExample(
                    caption = "Перебираем все адреса сети",
                    code = """
                        from ipaddress import *
                        k = 0
                        for ip in ip_network('10.20.30.40/255.255.255.240', 0):
                            if f'{ip:b}'.count('1') % 3 == 0:
                                k += 1
                        print(k)
                    """.trimIndent(),
                    result = "5",
                ),
            ),
        ),
        SheetSection(
            number = 8,
            title = "Пример 2: перебор значения байта",
            lead = "Условие: для адреса 77.100.A.1 с маской 255.255.240.0 найдите наибольшее A от 0 до 255, при котором адрес сети равен 77.100.32.0.",
            examples = listOf(
                CodeExample(
                    caption = "Проверяем каждое A",
                    code = """
                        from ipaddress import *
                        best = None
                        for A in range(256):
                            net = ip_network(f'77.100.{A}.1/255.255.240.0', 0)
                            if str(net.network_address) == '77.100.32.0':
                                best = A
                        print(best)
                    """.trimIndent(),
                    result = "47",
                ),
            ),
        ),
        SheetSection(
            number = 9,
            title = "Пример 3: подбор маски",
            lead = "Условие: для узла 77.100.50.3 адрес сети равен 77.100.48.0. Сколько масок /0 … /32 дают такой адрес сети и при этом в сети не меньше 4 адресов?",
            examples = listOf(
                CodeExample(
                    caption = "Перебираем маски range(33)",
                    code = """
                        from ipaddress import *
                        c = 0
                        for mask in range(33):
                            net = ip_network(f'77.100.50.3/{mask}', 0)
                            if str(net.network_address) == '77.100.48.0' and net.num_addresses >= 4:
                                c += 1
                        print(c)
                    """.trimIndent(),
                    result = "3",
                ),
            ),
        ),
        SheetSection(
            number = 10,
            title = "Важные моменты",
            lead = "• Каждое число — ровно 8 двоичных цифр.\n• Адрес сети = адрес узла И маска, побитово.\n• Число адресов = 2 в степени (32 − длина маски).\n• Аргумент 0 в ip_network() нужен, если адрес узла не совпадает с адресом сети; без него будет ошибка.\n• Перебор масок: range(33) даёт /0 … /32.",
        ),
    ),
)
