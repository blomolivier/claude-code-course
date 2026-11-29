# Эталонное решение 02

## Итоговая структура `work/`

```text
work/
├── CLAUDE.md                    # ← solution/CLAUDE.md (17 строк)
├── CLAUDE.local.md
├── docs/
│   ├── glossary.md
│   └── decisions.md
└── .claude/
    └── rules/                   # ← ../examples/.claude/rules/
        ├── code-style.md        # всегда
        ├── testing.md           # src/test/kotlin/**/*.kt
        ├── storage.md           # Storage.kt, Task.kt
        └── cli-messages.md      # Cli.kt
```

Правила целиком лежат в [`../examples/.claude/rules/`](../examples/.claude/rules/).

## Часть C: ожидаемое изменение

```kotlin
@Serializable
data class Task(
    val id: Int,
    val title: String,
    val done: Boolean = false,
    val createdAt: String = "",   // значение по умолчанию → старые файлы читаются
)
```

Значение даты при создании задачи заполняется в `Storage.add`, например
`Instant.now().toString()`, а не в конструкторе по умолчанию. Иначе у старых задач при каждой
загрузке появлялась бы новая «дата создания».

## Классификация (часть D)

| # | Инструкция | Куда | Почему |
|---|-----------|------|--------|
| 1 | Команда для тестов | `CLAUDE.md` | Нужна в каждой сессии, это одна строка |
| 2 | Сообщения в `Cli.kt` на английском | rule, `paths: src/main/kotlin/todo/Cli.kt` | Касается одного файла |
| 3 | Как подготовить релиз | skill | Многошаговая процедура, нужна изредка |
| 4 | Нельзя удалять `src/test/` | `permissions.deny` (или hook) | Нужна гарантия, а не просьба |
| 5 | `kotlin.io.path` вместо `java.io.File` | rule без `paths` (`code-style.md`) | Касается всего кода |
| 6 | Имена SQL-миграций | rule, `paths: src/main/resources/db/migration/**` | Нужна только при работе с миграциями |

Упрощённый пример запрета для п. 4 в `.claude/settings.json`. Он ловит только одно написание
команды; надёжнее делать такую защиту hook'ом, и это тема модуля 06:

```json
{
  "permissions": {
    "deny": ["Bash(rm -rf src/test*)"]
  }
}
```
