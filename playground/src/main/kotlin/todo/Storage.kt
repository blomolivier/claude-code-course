package todo

import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.nio.file.Path
import kotlin.io.path.exists
import kotlin.io.path.readText
import kotlin.io.path.writeText

class Storage(private val path: Path = Path.of("todos.json")) {

    private val json = Json {
        prettyPrint = true
        ignoreUnknownKeys = true
    }

    fun load(): List<Task> {
        if (!path.exists()) return emptyList()
        return json.decodeFromString<List<Task>>(path.readText())
    }

    fun save(tasks: List<Task>) {
        path.writeText(json.encodeToString(tasks))
    }

    fun add(title: String): Task {
        val tasks = load()
        val nextId = (tasks.maxOfOrNull { it.id } ?: 0) + 1
        val task = Task(id = nextId, title = title)
        save(tasks + task)
        return task
    }

    fun markDone(id: Int): Task {
        val tasks = load()
        val task = tasks.find { it.id == id }
            ?: throw NoSuchElementException("Task $id not found")
        val updated = task.copy(done = true)
        save(tasks.map { if (it.id == id) updated else it })
        return updated
    }
}
