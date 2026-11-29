---
paths:
  - "src/test/kotlin/**/*.kt"
---

# Правила для тестов

- Тесты на `kotlin.test` поверх JUnit 5; аннотация `@Test` из `kotlin.test`.
- Тесты хранилища получают временную папку через `@TempDir lateinit var dir: Path`.
- Никогда не читай и не пиши реальный `todos.json` в папке проекта.
- Имена в camelCase: `<что><When/Returns/Throws><условие>`, например `markDoneThrowsWhenIdUnknown`.
- На каждую ветку ошибки — отдельный тест; исключения проверяй через `assertFailsWith<...>`.
