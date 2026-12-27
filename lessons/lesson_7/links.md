# Полезные ссылки к Уроку 7: массивы

> Подборка бесплатных материалов на **русском** 🇷🇺 и **английском** 🇬🇧 языках. Проходить всё не нужно: выбери один источник, который тебе ближе, а остальные держи как справочник.
>
> Главное правило прежнее: чтение **не заменяет практику**. Тема массивов особенно хорошо даётся через рисование: пока сам не нарисуешь на бумаге ячейки и стрелки ссылок для `b = a`, разница между «копией массива» и «копией ссылки» до конца не уляжется.

---

## 📘 Официальная документация

- **Массивы (учебник Oracle)** — 👉 [https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html)
  🇬🇧 *Классическое описание: объявление, создание, инициализатор, многомерные массивы и копирование.* Обрати внимание на картинку массива с индексами в начале страницы — она совпадает с нашей схемой из [`program.md`, раздел 2](./program.md#2-что-такое-массив).

- **Класс `Arrays`** — 👉 [https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html)
  🇬🇧 *Полный список методов.* Найди на странице `toString`, `sort`, `fill`, `copyOf`, `copyOfRange`, `equals` и сравни с таблицей из [`program.md`, раздел 13](./program.md#13-класс-arrays). Методов гораздо больше — и у каждого есть версии для `int[]`, `double[]`, `char[]` и других типов.

- **for-each (учебник Oracle)** — 👉 [https://docs.oracle.com/javase/tutorial/java/nutsandbolts/for.html](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/for.html)
  🇬🇧 *Та же страница про `for`, что и на прошлом уроке.* Теперь читай её вторую половину — про «enhanced for».

---

## 📖 Учебники для чтения

- **dev.java: массивы** — 👉 [https://dev.java/learn/language-basics/arrays/](https://dev.java/learn/language-basics/arrays/)
  🇬🇧 *Современный официальный учебник от команды Java.* Коротко и по делу, с примерами `Arrays.toString` и копирования.

- **W3Schools: массивы** — 👉 [https://www.w3schools.com/java/java_arrays.asp](https://www.w3schools.com/java/java_arrays.asp), **обход циклом** — 👉 [https://www.w3schools.com/java/java_arrays_loop.asp](https://www.w3schools.com/java/java_arrays_loop.asp), **двумерные** — 👉 [https://www.w3schools.com/java/java_arrays_multi.asp](https://www.w3schools.com/java/java_arrays_multi.asp)
  🇬🇧 *Три короткие страницы с кнопкой «Try it Yourself».* Удобно быстро проверить идею без IDEA.

- **Metanit: руководство по Java** — 👉 [https://metanit.com/java/tutorial/](https://metanit.com/java/tutorial/)
  🇷🇺 *Подробный учебник на русском.* В главе 2 «Основы программирования на Java» найди раздел «Массивы».

---

## 🎓 Курс, который идёт параллельно нашему

- **Java Programming MOOC (Университет Хельсинки): массивы** — 👉 [https://java-programming.mooc.fi/part-3/3-arrays](https://java-programming.mooc.fi/part-3/3-arrays)
  🇬🇧 *Один из лучших бесплатных курсов Java в мире.* Раздел объясняет массивы через ссылки и сразу показывает поиск, обмен элементов и копирование. Перед ним в курсе идёт раздел про списки (`ArrayList`) — это «массивы, которые умеют расти», мы до них ещё дойдём, пока можно пропустить.

---

## 🧰 Инструменты

- **Java Tutor (Python Tutor для Java)** — 👉 [https://pythontutor.com/java.html](https://pythontutor.com/java.html)
  🇬🇧 *Визуализатор выполнения кода в браузере.* Для этого урока — самый полезный инструмент: он **рисует массивы и стрелки ссылок**. Вставь туда `int[] a = {1, 2, 3}; int[] b = a; b[0] = 99;` и нажимай **Next** — увидишь две стрелки на один массив. Затем замени вторую строку на `int[] b = a.clone();` и сравни.

- **VisuAlgo: сортировки** — 👉 [https://visualgo.net/en/sorting](https://visualgo.net/en/sorting)
  🇬🇧 *Анимация алгоритмов сортировки.* Выбери вверху **Bubble Sort** и посмотри, как «всплывает» наибольший элемент. Затем сравни с другими алгоритмами — например, **Merge Sort**: так работают по-настоящему быстрые сортировки.

- **IntelliJ IDEA: точки останова, включая точки на исключения** — 👉 [https://www.jetbrains.com/help/idea/using-breakpoints.html](https://www.jetbrains.com/help/idea/using-breakpoints.html)
  🇬🇧 *Раздел «Exception breakpoints»* дополняет [`instruction.md`, раздел 2.4](./instruction.md#24-точка-останова-на-исключение-остановись-в-момент-падения).

- **IntelliJ IDEA: конфигурация запуска** — 👉 [https://www.jetbrains.com/help/idea/run-debug-configuration-application.html](https://www.jetbrains.com/help/idea/run-debug-configuration-application.html)
  🇬🇧 *Поля Program arguments и Redirect input* из [`instruction.md`, разделы 5 и 6](./instruction.md#5-быстрый-ввод-большого-количества-данных).

- **IntelliJ IDEA: постфиксные шаблоны** — 👉 [https://www.jetbrains.com/help/idea/auto-completing-code.html#postfix_completion](https://www.jetbrains.com/help/idea/auto-completing-code.html#postfix_completion)
  🇬🇧 *Как работают `.fori`, `.for`, `.forr`* и другие сокращения после точки.

---

## С чего начать (рекомендованный порядок)

1. Прочитай [`program.md`](./program.md) и набери все примеры **руками**, не копируя.
2. Открой [`presentation.html`](./presentation.html) и покрути интерактивные примеры: особенно ячейки с индексами, пошаговый обход, разворот, стрелки ссылок и пузырёк.
3. Вставь примеры из раздела 12 в **Java Tutor** и посмотри на стрелки.
4. Пройди раздел MOOC «Arrays» и сделай упражнения в нём.
5. Сделай упражнение с отладчиком из [`instruction.md`, раздел 2.5](./instruction.md#25-упражнение-поймать-выход-за-границу).
6. Остальное — как справочник, когда что-то забылось.
