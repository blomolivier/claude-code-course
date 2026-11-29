package todo

import org.junit.jupiter.api.io.TempDir
import java.nio.file.Path
import kotlin.io.path.writeText
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class StorageTest {

    @TempDir
    lateinit var dir: Path

    private val file: Path by lazy { dir.resolve("todos.json") }
    private val storage: Storage by lazy { Storage(file) }

    @Test
    fun loadReturnsEmptyListWhenFileMissing() {
        assertEquals(emptyList(), storage.load())
    }

    @Test
    fun addAssignsIncrementingIds() {
        val first = storage.add("first")
        val second = storage.add("second")
        assertEquals(1 to 2, first.id to second.id)
    }

    @Test
    fun markDoneUpdatesTask() {
        val task = storage.add("task")
        storage.markDone(task.id)
        assertTrue(storage.load().single().done)
    }

    @Test
    fun markDoneThrowsWhenIdUnknown() {
        assertFailsWith<NoSuchElementException> { storage.markDone(42) }
    }

    @Test
    fun loadReadsOldFileWithoutOptionalFields() {
        file.writeText("""[{"id": 1, "title": "old"}]""")
        assertEquals(listOf(Task(id = 1, title = "old", done = false)), storage.load())
    }
}
