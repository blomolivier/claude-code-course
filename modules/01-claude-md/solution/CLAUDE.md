# todo-cli

Консольный список задач на Kotlin (JVM), сборка Gradle (Kotlin DSL).
Термины проекта: @docs/glossary.md

## Команды

- Тесты: `./gradlew test` (Windows: `.\gradlew.bat test`). Запускай после каждого изменения кода.
- Запуск: `./gradlew run --args="add Buy milk"`

## Структура

- `src/main/kotlin/todo/Cli.kt` — `runCli`: разбор аргументов и вывод. Логики хранения здесь нет.
- `src/main/kotlin/todo/Storage.kt` — вся работа с `todos.json`.
- `src/main/kotlin/todo/Task.kt` — `@Serializable data class Task`.
- `src/test/kotlin/todo/` — JUnit 5 через `kotlin.test`, файл `<Class>Test.kt` на класс.

## Соглашения

- Зависимости: только stdlib и kotlinx.serialization. Новые зависимости — сначала спроси.
- У публичных функций явно указан тип возврата.
- Сообщения CLI и комментарии в коде — на английском.
- Формат `todos.json` обратно совместим: новое поле `Task` всегда со значением по умолчанию
  в конструкторе, иначе старые файлы не прочитаются (`MissingFieldException`).
- Новая команда CLI = ветка в `when` внутри `runCli` + строка в `USAGE` + тест.
