# todo-cli

Консольный список задач на Python 3.10+, только стандартная библиотека.
Термины проекта: @docs/glossary.md

## Команды

- Запуск: `python -m todo <add|list|done> ...`
- Тесты: `python -m unittest discover -s tests`. Запускай после каждого изменения кода.

## Структура

- `todo/cli.py` — argparse и вывод; логики хранения здесь нет.
- `todo/storage.py` — вся работа с `todos.json`.
- `todo/models.py` — dataclass `Task`.
- `tests/` — unittest, файл `test_<module>.py` на модуль.

Подробные правила лежат в `.claude/rules/`.
