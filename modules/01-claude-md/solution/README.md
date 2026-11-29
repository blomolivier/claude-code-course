# Эталонное решение 01

Файлы в этой папке повторяют то, что должно получиться в `work/`:

```text
work/
├── CLAUDE.md          # ← solution/CLAUDE.md
├── CLAUDE.local.md    # ← solution/CLAUDE.local.md (в .gitignore!)
└── docs/glossary.md   # ← solution/docs/glossary.md
```

## Разбор решения

- **Команды** даны точно, с указанием, когда их запускать.
- **Структура** указывает границы ответственности: «логики хранения здесь нет». Это не даёт Claude
  смешивать слои.
- **Правило совместимости** указывает конкретное место (`Task.from_dict`), а не просто
  «будь осторожен».
- **Глоссарий** вынесен в отдельный файл и подключён импортом. Контекст это не экономит, зато
  главный файл остаётся читаемым.
- **CLAUDE.local.md** содержит легко проверяемый маркер.

## Ожидаемое изменение для `priority`

```python
@dataclass
class Task:
    id: int
    title: str
    done: bool = False
    priority: int = 0

    @classmethod
    def from_dict(cls, data: dict) -> "Task":
        return cls(
            id=data["id"],
            title=data["title"],
            done=data.get("done", False),
            priority=data.get("priority", 0),
        )
```

Плюс тест, который загружает JSON **без** `priority` и проверяет значение `0`.
