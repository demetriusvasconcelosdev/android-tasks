package dev.study.androidtasks.domain

data class Task(val name: String, val done: Boolean = false)
class TaskList(private val tasks: MutableList<Task>) {
    val size get() = tasks.size
    operator fun get(i: Int) = tasks[i]
    fun add(title: String) { require(title.isNotBlank()); tasks.add(Task(title.trim())) }
    fun complete(index: Int, done: Boolean) { tasks[index] = tasks[index].copy(done = done) }
    fun remove(index: Int) { tasks.removeAt(index) }
}
