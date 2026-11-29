# todo-cli

Консольный список задач на Kotlin (JVM), сборка Gradle (Kotlin DSL).
Термины проекта: @docs/glossary.md

## Команды

- Тесты: `./gradlew test` (Windows: `.\gradlew.bat test`). Запускай после каждого изменения кода.
- Запуск: `./gradlew run --args="add Buy milk"`

## Структура

- `src/main/kotlin/todo/Cli.kt` — `runCli`: аргументы и вывод; логики хранения здесь нет.
- `src/main/kotlin/todo/Storage.kt` — вся работа с `todos.json`.
- `src/main/kotlin/todo/Task.kt` — `@Serializable data class Task`.
- `src/test/kotlin/todo/` — JUnit 5 через `kotlin.test`.

Подробные правила лежат в `.claude/rules/`.
