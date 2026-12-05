# Полезные ссылки к Уроку 5: условия

> Подборка бесплатных материалов на **русском** 🇷🇺 и **английском** 🇬🇧 языках. Проходить всё не нужно: выбери один источник, который тебе ближе, а остальные держи как справочник.
>
> Главное правило прежнее: чтение **не заменяет практику**. Одна программа, которая принимает решение о чём-то из твоей жизни, полезнее трёх прочитанных статей.

---

## 📘 Официальная документация

- **`if-then` и `if-then-else` (учебник Oracle)** — 👉 [https://docs.oracle.com/javase/tutorial/java/nutsandbolts/if.html](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/if.html)
  🇬🇧 *Классическое объяснение условий с примером про оценки.* Сравни их цепочку `else if` с нашей из раздела 4.

- **Оператор `switch` (учебник Oracle)** — 👉 [https://docs.oracle.com/javase/tutorial/java/nutsandbolts/switch.html](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/switch.html)
  🇬🇧 *Подробно про классический `switch`, провал и `switch` по строкам.* Учебник старый, поэтому формы со стрелками здесь нет — о ней в dev.java ниже.

- **Операторы сравнения и логические операторы (учебник Oracle)** — 👉 [https://docs.oracle.com/javase/tutorial/java/nutsandbolts/op2.html](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/op2.html)
  🇬🇧 *`==`, `!=`, `&&`, `||` и тернарный оператор `?:` на одной странице.*

- **Класс `String`** — 👉 [https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html)
  🇬🇧 *Найди на странице `equals`, `equalsIgnoreCase` и `isEmpty`.* Прочитай их короткие описания — пригодится в задаче 5.

- **Класс `Scanner`** — 👉 [https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Scanner.html](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Scanner.html)
  🇬🇧 *Найди `hasNextInt` и `hasNextDouble`.* Обрати внимание на фразу «The scanner does not advance past any input» — это и есть «посмотреть, не забирая».

---

## 📖 Учебники для чтения

- **dev.java: управление потоком выполнения** — 👉 [https://dev.java/learn/language-basics/controlling-flow/](https://dev.java/learn/language-basics/controlling-flow/)
  🇬🇧 *Современный официальный учебник от команды Java.* Условия, `switch`, а заодно и циклы — тема следующего урока. Оттуда же по ссылкам в меню слева можно перейти к статье о `switch`-выражениях.

- **W3Schools: `if` / `else`** — 👉 [https://www.w3schools.com/java/java_conditions.asp](https://www.w3schools.com/java/java_conditions.asp), **`else if`** — 👉 [https://www.w3schools.com/java/java_conditions_elseif.asp](https://www.w3schools.com/java/java_conditions_elseif.asp)
  🇬🇧 *Коротко и с кнопкой «Try it Yourself».* Удобно, чтобы быстро что-то проверить без IDEA.

- **W3Schools: тернарный оператор** — 👉 [https://www.w3schools.com/java/java_conditions_shorthand.asp](https://www.w3schools.com/java/java_conditions_shorthand.asp)
  🇬🇧 *Одна короткая страница про `? :`.*

- **W3Schools: `switch`** — 👉 [https://www.w3schools.com/java/java_switch.asp](https://www.w3schools.com/java/java_switch.asp)
  🇬🇧 *Классический `switch` с `break` и `default`.*

- **W3Schools: `boolean`** — 👉 [https://www.w3schools.com/java/java_booleans.asp](https://www.w3schools.com/java/java_booleans.asp)
  🇬🇧 *Логические значения и выражения — повторение основы, на которой стоит весь урок.*

- **Metanit: руководство по Java** — 👉 [https://metanit.com/java/tutorial/](https://metanit.com/java/tutorial/)
  🇷🇺 *Подробный учебник на русском.* В главе 2 «Основы программирования на Java» найди разделы про условные конструкции и логические операции.

---

## 🎓 Курс, который идёт параллельно нашему

- **Java Programming MOOC (Университет Хельсинки): условные операторы** — 👉 [https://java-programming.mooc.fi/part-1/6-conditional-statements](https://java-programming.mooc.fi/part-1/6-conditional-statements)
  🇬🇧 *Один из лучших бесплатных курсов Java в мире.* Этот раздел — ровно наша тема: `if`, `else if`, логические операторы, сравнение строк через `equals`. В конце — много упражнений, очень рекомендую их сделать.

---

## 🧰 Инструменты

- **IntelliJ IDEA: отладка первой программы** — 👉 [https://www.jetbrains.com/help/idea/debugging-your-first-java-application.html](https://www.jetbrains.com/help/idea/debugging-your-first-java-application.html)
  🇬🇧 *Пошаговое руководство с картинками:* точки останова, шаги, просмотр переменных. Дополняет [`instruction.md`, раздел 1](./instruction.md#1-отладчик-смотрим-по-какой-ветке-пошла-программа).

- **IntelliJ IDEA: точки останова** — 👉 [https://www.jetbrains.com/help/idea/using-breakpoints.html](https://www.jetbrains.com/help/idea/using-breakpoints.html)
  🇬🇧 *Всё о точках останова.* Загляни в раздел про условные точки останова (condition) — они останавливают программу, только когда выражение истинно. Очень пригодятся на уроке про циклы.

---

## С чего начать (рекомендованный порядок)

1. Прочитай [`program.md`](./program.md) и набери все примеры **руками**, не копируя.
2. Открой [`presentation.html`](./presentation.html) и покрути интерактивные примеры: особенно цепочку `else if`, короткое замыкание и `switch` без `break`.
3. Пройди раздел MOOC «Conditional statements» и сделай упражнения в нём.
4. Пройди упражнение с отладчиком из [`instruction.md`, раздел 1.5](./instruction.md#15-упражнение-увидеть-ветвление-своими-глазами).
5. Остальное — как справочник, когда что-то забылось.
