# todo-cli — учебный проект

Маленькое консольное приложение для списка задач. На нём выполняются все задания курса.

## Запуск

```bash
python -m todo add "Купить молоко"
python -m todo list
python -m todo done 1
```

Задачи хранятся в файле `todos.json` в текущей папке.

## Тесты

```bash
python -m unittest discover -s tests
```

## Структура

```text
todo/
├── __main__.py   # точка входа: python -m todo
├── cli.py        # разбор аргументов и вывод
├── models.py     # класс Task
└── storage.py    # чтение и запись todos.json
tests/
└── test_storage.py
```
