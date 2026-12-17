# Лабораторная работа №2

**Дисциплина:** Программирование

**Вариант:** 5904

## Описание

Программа моделирует сражение покемонов с использованием библиотеки Pokemon.jar.

## Покемоны

- Chatot
- Ferroseed → Ferrothorn
- Trapinch → Vibrava → Flygon

## Структура проекта

- `src/Main.java` — запуск сражения.
- `src/pokemons/` — классы покемонов.
- `src/moves/` — классы атак.
- `lib/` — библиотека Pokemon.jar.

## Используемые концепции

- Наследование
- Полиморфизм
- Инкапсуляция
- Переопределение методов
- Абстрактные классы

## Запуск на Helios

```bash
javac -encoding UTF-8 -cp lib/Pokemon.jar -d out $(find src -name "*.java")
java -cp "out:lib/Pokemon.jar" Main
```