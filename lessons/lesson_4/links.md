# Полезные ссылки к Уроку 4: ввод данных, операторы, приведение типов

> Подборка бесплатных материалов на **украинском** 🇺🇦, **русском** 🇷🇺 и **английском** 🇬🇧 языках. Проходить всё не нужно: выбери один источник, который тебе ближе, а остальные держи как справочник.
>
> Главное правило прежнее: чтение **не заменяет практику**. Напиши свою программу, которая что-то спрашивает, — это полезнее трёх прочитанных статей.

---

## 📘 Официальная документация

Документация на английском, но её стоит научиться открывать уже сейчас: это первоисточник, на который ссылаются все остальные.

- **Класс `Scanner`** — 👉 [https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Scanner.html](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Scanner.html)
  🇬🇧 *Все методы сканера.* Найди на странице `nextInt`, `nextLine`, `useLocale` и прочитай короткие описания — так ты увидишь, как устроена справка по любому классу Java.

- **Класс `Math`** — 👉 [https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html)
  🇬🇧 *Полный список математических методов.* Найди `round` и обрати внимание на тип, который он возвращает, — это `long`, как мы и разбирали.

- **Синтаксис шаблонов `printf`** — 👉 [https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Formatter.html](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Formatter.html)
  🇬🇧 *Все спецификаторы формата.* Подробно и сложно — возвращайся сюда, когда понадобится что-то сверх `%d`, `%.2f`, `%s`.

- **Операторы Java (официальный учебник Oracle)** — 👉 [https://docs.oracle.com/javase/tutorial/java/nutsandbolts/operators.html](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/operators.html)
  🇬🇧 *Классическая таблица приоритетов операторов.* Старый учебник, но про операторы в нём всё по-прежнему верно.

---

## 📖 Учебники для чтения

- **dev.java: операторы** — 👉 [https://dev.java/learn/language-basics/using-operators/](https://dev.java/learn/language-basics/using-operators/)
  🇬🇧 *Современный официальный учебник от команды Java.* Хорошие примеры про инкремент, сравнение и приоритеты. Полный список операторов — на соседней странице [all-operators](https://dev.java/learn/language-basics/all-operators/).

- **dev.java: примитивные типы** — 👉 [https://dev.java/learn/language-basics/primitive-types/](https://dev.java/learn/language-basics/primitive-types/)
  🇬🇧 *Границы типов и литералы.* Полезно, чтобы ещё раз увидеть «лестницу типов» из раздела 6 урока.

- **W3Schools: ввод данных** — 👉 [https://www.w3schools.com/java/java_user_input.asp](https://www.w3schools.com/java/java_user_input.asp)
  🇬🇧 *Коротко и с кнопкой «Try it Yourself».* Удобная таблица методов `Scanner`.

- **W3Schools: приведение типов** — 👉 [https://www.w3schools.com/java/java_type_casting.asp](https://www.w3schools.com/java/java_type_casting.asp)
  🇬🇧 *Расширение и сужение на простых примерах.*

- **W3Schools: операторы** — 👉 [https://www.w3schools.com/java/java_operators.asp](https://www.w3schools.com/java/java_operators.asp) и **класс Math** — 👉 [https://www.w3schools.com/java/java_math.asp](https://www.w3schools.com/java/java_math.asp)
  🇬🇧 *Справочные странички, к которым удобно возвращаться.*

- **Metanit: руководство по Java** — 👉 [https://metanit.com/java/tutorial/](https://metanit.com/java/tutorial/)
  🇷🇺 *Подробный учебник на русском.* В главе 2 «Основы программирования на Java» найди разделы про операции, преобразования базовых типов и консольный ввод-вывод.

---

## 🎓 Курс, который идёт параллельно нашему

- **Java Programming MOOC (Университет Хельсинки): чтение ввода** — 👉 [https://java-programming.mooc.fi/part-1/3-reading](https://java-programming.mooc.fi/part-1/3-reading)
  🇬🇧 *Один из лучших бесплатных курсов Java в мире.* Этот раздел — ровно наша тема, с упражнениями. Следующий раздел про вычисления — 👉 [https://java-programming.mooc.fi/part-1/5-calculating](https://java-programming.mooc.fi/part-1/5-calculating).

---

## 🧰 Инструменты

- **IntelliJ IDEA: запуск программ** — 👉 [https://www.jetbrains.com/help/idea/running-applications.html](https://www.jetbrains.com/help/idea/running-applications.html)
  🇬🇧 *Как устроено окно Run* — то самое, в которое ты теперь вводишь данные.

---

## С чего начать (рекомендованный порядок)

1. Прочитай [`program.md`](./program.md) и набери все примеры **руками**, не копируя.
2. Пройди раздел MOOC «Reading input» и сделай упражнения в нём.
3. Открой документацию `Scanner` и найди там методы, которые мы разбирали, — просто чтобы привыкнуть к виду справки.
4. Остальное — как справочник, когда что-то забылось.
