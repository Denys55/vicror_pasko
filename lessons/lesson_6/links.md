# Полезные ссылки к Уроку 6: циклы

> Подборка бесплатных материалов на **украинском** 🇺🇦, **русском** 🇷🇺 и **английском** 🇬🇧 языках. Проходить всё не нужно: выбери один источник, который тебе ближе, а остальные держи как справочник.
>
> Главное правило прежнее: чтение **не заменяет практику**. Циклы особенно коварны: пока сам не поймаешь бесконечный цикл и не найдёшь, почему он не останавливается, тема до конца не уляжется.

---

## 📘 Официальная документация

- **`while` и `do-while` (учебник Oracle)** — 👉 [https://docs.oracle.com/javase/tutorial/java/nutsandbolts/while.html](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/while.html)
  🇬🇧 *Коротко и точно: синтаксис и разница между двумя циклами.* Обрати внимание на пример бесконечного цикла `while (true)`.

- **`for` (учебник Oracle)** — 👉 [https://docs.oracle.com/javase/tutorial/java/nutsandbolts/for.html](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/for.html)
  🇬🇧 *Три части заголовка, область видимости счётчика.* Вторая половина страницы — про «улучшенный for» для массивов: это тема следующего урока, пока можно пропустить.

- **`break`, `continue` и метки (учебник Oracle)** — 👉 [https://docs.oracle.com/javase/tutorial/java/nutsandbolts/branch.html](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/branch.html)
  🇬🇧 *Здесь же примеры `break` с меткой для вложенных циклов.* Примеры используют массивы, но идея понятна и без них.

- **Класс `Math`** — 👉 [https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html)
  🇬🇧 *Найди на странице `random()`.* Прочитай, в каком диапазоне он возвращает число, и сравни с таблицей из [`program.md`, раздел 15.3](./program.md#153-случайные-числа).

---

## 📖 Учебники для чтения

- **dev.java: управление потоком выполнения** — 👉 [https://dev.java/learn/language-basics/controlling-flow/](https://dev.java/learn/language-basics/controlling-flow/)
  🇬🇧 *Современный официальный учебник от команды Java.* Тот же раздел, что и на прошлом уроке: теперь читай его вторую половину — про `while`, `do-while`, `for`, `break` и `continue`.

- **W3Schools: `while`** — 👉 [https://www.w3schools.com/java/java_while_loop.asp](https://www.w3schools.com/java/java_while_loop.asp), **`for`** — 👉 [https://www.w3schools.com/java/java_for_loop.asp](https://www.w3schools.com/java/java_for_loop.asp)
  🇬🇧 *Коротко и с кнопкой «Try it Yourself».* Удобно быстро проверить идею без IDEA.

- **W3Schools: вложенные циклы** — 👉 [https://www.w3schools.com/java/java_for_loop_nested.asp](https://www.w3schools.com/java/java_for_loop_nested.asp)
  🇬🇧 *Одна короткая страница с примером внешнего и внутреннего цикла.*

- **W3Schools: `break` и `continue`** — 👉 [https://www.w3schools.com/java/java_break.asp](https://www.w3schools.com/java/java_break.asp)
  🇬🇧 *Примеры для `for` и `while`.*

- **Metanit: руководство по Java** — 👉 [https://metanit.com/java/tutorial/](https://metanit.com/java/tutorial/)
  🇷🇺 *Подробный учебник на русском.* В главе 2 «Основы программирования на Java» найди раздел «Циклы».

---

## 🎓 Курс, который идёт параллельно нашему

- **Java Programming MOOC (Университет Хельсинки): повторение** — 👉 [https://java-programming.mooc.fi/part-2/2-repeating](https://java-programming.mooc.fi/part-2/2-repeating)
  🇬🇧 *Один из лучших бесплатных курсов Java в мире.* Раздел начинается с `while (true)` и `break` — ровно как наш раздел 13 — и показывает много задач с вводом.

- **Тот же курс: ещё о циклах** — 👉 [https://java-programming.mooc.fi/part-2/3-more-loops](https://java-programming.mooc.fi/part-2/3-more-loops)
  🇬🇧 *`while` с условием, `for`, накопители и задачи на вычисления.* В конце — много упражнений, очень рекомендую их сделать.

---

## 🧰 Инструменты

- **Java Tutor (Python Tutor для Java)** — 👉 [https://pythontutor.com/java.html](https://pythontutor.com/java.html)
  🇬🇧 *Визуализатор выполнения кода в браузере.* Вставь туда любой цикл из урока и нажимай **Next**: справа будут видны значения переменных на каждом шаге. По сути, это автоматическая трассировочная таблица. Ввод с клавиатуры там не поддерживается, поэтому задавай значения прямо в коде.

- **IntelliJ IDEA: точки останова** — 👉 [https://www.jetbrains.com/help/idea/using-breakpoints.html](https://www.jetbrains.com/help/idea/using-breakpoints.html)
  🇬🇧 *Раздел про условные точки останова (Condition)* — главный инструмент отладки циклов. Дополняет [`instruction.md`, раздел 2.2](./instruction.md#22-условная-точка-останова-остановись-на-500-й-итерации).

- **IntelliJ IDEA: просмотр остановленной программы** — 👉 [https://www.jetbrains.com/help/idea/examining-suspended-program.html](https://www.jetbrains.com/help/idea/examining-suspended-program.html)
  🇬🇧 *Панель Variables, Watches и вычисление выражений.*

- **IntelliJ IDEA: шаблоны кода** — 👉 [https://www.jetbrains.com/help/idea/using-live-templates.html](https://www.jetbrains.com/help/idea/using-live-templates.html)
  🇬🇧 *Как работают `fori`, `sout` и другие сокращения* и как создать свои.

---

## С чего начать (рекомендованный порядок)

1. Прочитай [`program.md`](./program.md) и набери все примеры **руками**, не копируя.
2. Открой [`presentation.html`](./presentation.html) и покрути интерактивные примеры: особенно пошаговое выполнение `while`, порядок частей `for`, бесконечные циклы и рисование вложенными циклами.
3. Вставь пару циклов из урока в **Java Tutor** и посмотри, как меняются переменные.
4. Пройди разделы MOOC «Repeating» и «More loops» и сделай упражнения в них.
5. Сделай упражнение с отладчиком из [`instruction.md`, раздел 2.5](./instruction.md#25-упражнение-поймать-бесконечный-цикл).
6. Остальное — как справочник, когда что-то забылось.
