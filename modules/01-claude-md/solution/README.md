# Эталонное решение 01

Файлы в этой папке повторяют то, что должно получиться в `work/`:

```text
work/
├── CLAUDE.md          # ← solution/CLAUDE.md
├── CLAUDE.local.md    # ← solution/CLAUDE.local.md (в .gitignore!)
└── docs/glossary.md   # ← solution/docs/glossary.md
```

## Разбор решения

- **Команды** даны точно, для обеих ОС, с указанием, когда их запускать.
- **Структура** указывает границы ответственности: «логики хранения здесь нет». Это не даёт Claude
  смешивать слои.
- **Правило совместимости** объясняет, *почему* нужно значение по умолчанию: без него
  kotlinx.serialization выбросит `MissingFieldException` на старом файле. Правило с причиной
  соблюдается лучше, чем голый запрет.
- **Глоссарий** вынесен в отдельный файл и подключён импортом. Контекст это не экономит, зато
  главный файл остаётся читаемым.
- **CLAUDE.local.md** содержит легко проверяемый маркер.

## Ожидаемое изменение для `priority`

```kotlin
@Serializable
data class Task(
    val id: Int,
    val title: String,
    val done: Boolean = false,
    val priority: Int = 0,
)
```

Плюс тест в `StorageTest.kt`, который пишет в файл JSON **без** `priority` и проверяет,
что после загрузки `priority == 0`. Готовый образец такого теста уже есть:
`loadReadsOldFileWithoutOptionalFields`.
