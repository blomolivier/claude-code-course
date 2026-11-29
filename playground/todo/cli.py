import argparse

from todo.storage import Storage


def build_parser() -> argparse.ArgumentParser:
    parser = argparse.ArgumentParser(prog="todo", description="Простой список задач")
    sub = parser.add_subparsers(dest="command", required=True)

    add = sub.add_parser("add", help="добавить задачу")
    add.add_argument("title")

    sub.add_parser("list", help="показать задачи")

    done = sub.add_parser("done", help="отметить задачу выполненной")
    done.add_argument("id", type=int)

    return parser


def main(argv: list[str], storage: Storage | None = None) -> int:
    args = build_parser().parse_args(argv)
    storage = storage or Storage()

    if args.command == "add":
        task = storage.add(args.title)
        print(f"Добавлена задача #{task.id}: {task.title}")
    elif args.command == "list":
        tasks = storage.load()
        if not tasks:
            print("Задач нет")
        for task in tasks:
            mark = "x" if task.done else " "
            print(f"[{mark}] #{task.id} {task.title}")
    elif args.command == "done":
        try:
            task = storage.mark_done(args.id)
        except KeyError:
            print(f"Задача #{args.id} не найдена")
            return 1
        print(f"Выполнена задача #{task.id}: {task.title}")
    return 0
