# todo-cli — учебный проект

Маленькое консольное приложение для списка задач на Kotlin. На нём выполняются все задания курса.

## Открыть в IntelliJ IDEA

**File → Open…** → выберите папку проекта (`work/`) → **Open**. IntelliJ сама распознает
Gradle-проект и скачает зависимости. Если IDE попросит JDK, выберите **Download JDK** → версия 21.

## Запуск

В IntelliJ откройте `src/main/kotlin/todo/Main.kt`, нажмите зелёную стрелку ▶ рядом с `main`
и выберите **Modify Run Configuration…** → в поле *Program arguments* впишите, например, `add Buy milk`.

Из терминала:

```bash
./gradlew run --args="add Buy milk"      # macOS / Linux
.\gradlew.bat run --args="add Buy milk"  # Windows
```

Задачи хранятся в файле `todos.json` в папке проекта.

## Тесты

В IntelliJ: правый клик по папке `src/test/kotlin` → **Run 'Tests in…'**,
или вкладка **Gradle** → *Tasks → verification → test*.

Из терминала: `./gradlew test` (Windows: `.\gradlew.bat test`).

## Структура

```text
build.gradle.kts              # сборка: Kotlin, kotlinx.serialization, JUnit 5
src/main/kotlin/todo/
├── Main.kt                   # точка входа
├── Cli.kt                    # разбор аргументов и вывод (runCli)
├── Task.kt                   # data class Task (@Serializable)
└── Storage.kt                # чтение и запись todos.json
src/test/kotlin/todo/
└── StorageTest.kt
```
