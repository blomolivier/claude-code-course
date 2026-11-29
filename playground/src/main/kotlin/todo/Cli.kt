package todo

const val USAGE = "Usage: todo <add TITLE | list | done ID>"

/**
 * Runs one CLI command and returns the process exit code.
 * Output goes through [out] so tests can capture it.
 */
fun runCli(
    args: List<String>,
    storage: Storage = Storage(),
    out: (String) -> Unit = { println(it) },
): Int {
    when (args.firstOrNull()) {
        "add" -> {
            val title = args.drop(1).joinToString(" ")
            if (title.isBlank()) {
                out(USAGE)
                return 2
            }
            val task = storage.add(title)
            out("Added task #${task.id}: ${task.title}")
        }

        "list" -> {
            val tasks = storage.load()
            if (tasks.isEmpty()) out("No tasks")
            tasks.forEach { task ->
                val mark = if (task.done) "x" else " "
                out("[$mark] #${task.id} ${task.title}")
            }
        }

        "done" -> {
            val id = args.getOrNull(1)?.toIntOrNull()
            if (id == null) {
                out(USAGE)
                return 2
            }
            val task = try {
                storage.markDone(id)
            } catch (e: NoSuchElementException) {
                out("Task #$id not found")
                return 1
            }
            out("Completed task #${task.id}: ${task.title}")
        }

        else -> {
            out(USAGE)
            return 2
        }
    }
    return 0
}
