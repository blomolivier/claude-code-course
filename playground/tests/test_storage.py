import tempfile
import unittest
from pathlib import Path

from todo.storage import Storage


class StorageTest(unittest.TestCase):
    def setUp(self):
        self.tmp = tempfile.TemporaryDirectory()
        self.storage = Storage(Path(self.tmp.name) / "todos.json")

    def tearDown(self):
        self.tmp.cleanup()

    def test_empty_when_file_missing(self):
        self.assertEqual(self.storage.load(), [])

    def test_add_assigns_incrementing_ids(self):
        first = self.storage.add("first")
        second = self.storage.add("second")
        self.assertEqual((first.id, second.id), (1, 2))

    def test_mark_done(self):
        task = self.storage.add("task")
        self.storage.mark_done(task.id)
        self.assertTrue(self.storage.load()[0].done)

    def test_mark_done_unknown_id_raises(self):
        with self.assertRaises(KeyError):
            self.storage.mark_done(42)


if __name__ == "__main__":
    unittest.main()
