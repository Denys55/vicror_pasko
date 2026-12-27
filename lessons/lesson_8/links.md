# Полезные ссылки к Уроку 8: методы

> Подборка бесплатных материалов на **русском** 🇷🇺 и **английском** 🇬🇧 языках. Проходить всё не нужно: выбери один источник, который тебе ближе, а остальные держи как справочник.
>
> Главное правило прежнее: чтение **не заменяет практику**. Методы по-настоящему понимаешь в тот момент, когда берёшь свою старую длинную программу и разбиваешь её на части. Попробуй сделать это хотя бы с одним своим ДЗ из уроков 5–7.

---

## 📘 Официальная документация

- **Определение методов (учебник Oracle)** — 👉 [https://docs.oracle.com/javase/tutorial/java/javaOO/methods.html](https://docs.oracle.com/javase/tutorial/java/javaOO/methods.html)
  🇬🇧 *Из чего состоит объявление метода, правила имён и перегрузка.* Страница из раздела про классы, поэтому там встречаются слова «объект» и «класс» — пока их можно пропускать.

- **Передача аргументов в метод (учебник Oracle)** — 👉 [https://docs.oracle.com/javase/tutorial/java/javaOO/arguments.html](https://docs.oracle.com/javase/tutorial/java/javaOO/arguments.html)
  🇬🇧 *Параметры и аргументы, передача по значению.* Сравни с [`program.md`, раздел 8](./program.md#8-передача-аргументов-по-значению): там то же самое, но на массивах.

- **Возврат значения из метода (учебник Oracle)** — 👉 [https://docs.oracle.com/javase/tutorial/java/javaOO/returnvalue.html](https://docs.oracle.com/javase/tutorial/java/javaOO/returnvalue.html)
  🇬🇧 *`return`, `void` и типы результата.*

- **Как писать Javadoc** — 👉 [https://www.oracle.com/technical-resources/articles/java/javadoc-tool.html](https://www.oracle.com/technical-resources/articles/java/javadoc-tool.html)
  🇬🇧 *Официальное руководство по стилю документационных комментариев.* Длинное — достаточно посмотреть примеры с `@param` и `@return`.

---

## 📖 Учебники для чтения

- **dev.java: методы** — 👉 [https://dev.java/learn/classes-objects/defining-methods/](https://dev.java/learn/classes-objects/defining-methods/)
  🇬🇧 *Современный официальный учебник от команды Java.* Тоже в разделе про классы, но объяснение методов там короткое и понятное.

- **W3Schools: методы** — 👉 [https://www.w3schools.com/java/java_methods.asp](https://www.w3schools.com/java/java_methods.asp), **параметры** — 👉 [https://www.w3schools.com/java/java_methods_param.asp](https://www.w3schools.com/java/java_methods_param.asp), **перегрузка** — 👉 [https://www.w3schools.com/java/java_methods_overloading.asp](https://www.w3schools.com/java/java_methods_overloading.asp), **рекурсия** — 👉 [https://www.w3schools.com/java/java_recursion.asp](https://www.w3schools.com/java/java_recursion.asp)
  🇬🇧 *Короткие страницы с кнопкой «Try it Yourself».* Удобно быстро проверить идею без IDEA.

- **Metanit: руководство по Java** — 👉 [https://metanit.com/java/tutorial/](https://metanit.com/java/tutorial/)
  🇷🇺 *Подробный учебник на русском.* В главе 2 «Основы программирования на Java» найди разделы «Методы», «Параметры методов», «Оператор return», «Перегрузка методов» и «Рекурсивные функции».

---

## 🎓 Курс, который идёт параллельно нашему

- **Java Programming MOOC (Университет Хельсинки): собственные методы** — 👉 [https://java-programming.mooc.fi/part-2/4-methods](https://java-programming.mooc.fi/part-2/4-methods)
  🇬🇧 *Один из лучших бесплатных курсов Java в мире.* Раздел начинается с методов без параметров и постепенно доходит до параметров, `return` и стека вызовов. В конце — очень наглядный разбор того, что происходит в памяти при вызове метода. Упражнения там короткие — сделай как можно больше.

---

## 🧰 Инструменты

- **Java Tutor (Python Tutor для Java)** — 👉 [https://pythontutor.com/java.html](https://pythontutor.com/java.html)
  🇬🇧 *Визуализатор выполнения кода в браузере.* Для этого урока — самый полезный инструмент: слева он показывает **кадры стека** для каждого вызова, справа — массивы в куче. Вставь туда пример `sumOfSquares` из [`program.md`, раздел 12](./program.md#12-стек-вызовов) или рекурсивный `factorial` и нажимай **Next**: увидишь, как кадры появляются и исчезают.

- **IntelliJ IDEA: Extract Method** — 👉 [https://www.jetbrains.com/help/idea/extract-method.html](https://www.jetbrains.com/help/idea/extract-method.html)
  🇬🇧 *Как выделять код в метод.* Дополняет [`instruction.md`, раздел 1.1](./instruction.md#11-extract-method-выделить-код-в-метод).

- **IntelliJ IDEA: пошаговая отладка** — 👉 [https://www.jetbrains.com/help/idea/stepping-through-the-program.html](https://www.jetbrains.com/help/idea/stepping-through-the-program.html)
  🇬🇧 *Step Into, Step Over, Step Out, Smart Step Into и Reset Frame* из [`instruction.md`, раздел 2](./instruction.md#2-методы-в-отладчике).

- **Refactoring.Guru: что такое рефакторинг** — 👉 [https://refactoring.guru/ru/refactoring](https://refactoring.guru/ru/refactoring)
  🇷🇺 *Понятное введение в рефакторинг с картинками.* Загляни в каталог приёмов: самый первый из них — «Извлечение метода», ровно то, что мы делали в задаче 5.

---

## С чего начать (рекомендованный порядок)

1. Прочитай [`program.md`](./program.md) и набери все примеры **руками**, не копируя.
2. Открой [`presentation.html`](./presentation.html) и покрути интерактивные примеры: особенно стек вызовов, передачу массива в метод, выбор перегрузки и рекурсию.
3. Вставь пару примеров из урока в **Java Tutor** и посмотри на кадры стека.
4. Пройди раздел MOOC «Methods» и сделай упражнения в нём.
5. Сделай упражнение с отладчиком из [`instruction.md`, раздел 2.3](./instruction.md#23-упражнение-увидеть-стек).
6. Остальное — как справочник, когда что-то забылось.
