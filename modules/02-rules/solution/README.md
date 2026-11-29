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
        ├── testing.md           # tests/**/*.py
        ├── storage.md           # todo/storage.py, todo/models.py
        └── cli-messages.md      # todo/cli.py
```

Правила целиком лежат в [`../examples/.claude/rules/`](../examples/.claude/rules/).

## Классификация (часть D)

| # | Инструкция | Куда | Почему |
|---|-----------|------|--------|
| 1 | Команда для тестов | `CLAUDE.md` | Нужна в каждой сессии, это одна строка |
| 2 | Сообщения в `cli.py` на русском | rule, `paths: todo/cli.py` | Касается одного файла |
| 3 | Как подготовить релиз | skill | Многошаговая процедура, нужна изредка |
| 4 | Нельзя удалять `tests/` | `permissions.deny` (или hook) | Нужна гарантия, а не просьба |
| 5 | `pathlib` вместо `os.path` | rule без `paths` (`code-style.md`) | Касается всего кода |
| 6 | Имена SQL-миграций | rule, `paths: migrations/**` | Нужна только при работе с миграциями |

Упрощённый пример запрета для п. 4 в `.claude/settings.json`. Он ловит только одно написание
команды; надёжнее делать такую защиту hook'ом, и это тема модуля 06:

```json
{
  "permissions": {
    "deny": ["Bash(rm -rf tests*)"]
  }
}
```
