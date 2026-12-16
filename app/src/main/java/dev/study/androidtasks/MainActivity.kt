package dev.study.androidtasks

import dev.study.androidtasks.domain.*

import android.app.Activity
import android.os.Bundle
import android.widget.*

class MainActivity : Activity() {
    private lateinit var page: LinearLayout
    private fun label(title: String) = TextView(this).apply {
        text = title
        textSize = 22f
        setTextColor(0xff163949.toInt())
        setPadding(0, 24, 0, 24)
        page.addView(this)
    }
    private fun field(name: String) = EditText(this).apply { hint = name; page.addView(this) }
    private fun action(title: String, task: () -> Unit) {
        page.addView(Button(this).apply { text = title; setOnClickListener { task() } })
    }

    override fun onCreate(state: Bundle?) {
        super.onCreate(state)
        page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 96, 48, 96)
        }
        setContentView(ScrollView(this).apply { addView(page) })
        label("Minhas tarefas")

        val prefs = getSharedPreferences("tasks", MODE_PRIVATE)
        val store = dev.study.androidtasks.data.TaskStore(prefs)
        val items = store.read()
        fun refresh() {
            store.save(items)
            page.removeAllViews()
            label("Minhas tarefas")
            val title = field("Tarefa")
            action("Adicionar") {
                val name = title.text.toString().trim()
                if (name.isNotEmpty()) {
                    items.add(name)
                    refresh()
                }
            }
            for (i in 0 until items.size) {
                val item = items[i]
                page.addView(CheckBox(this).apply {
                    text = item.name
                    isChecked = item.done
                    setOnCheckedChangeListener { _, done -> items.complete(i, done); refresh() }
                })
                action("Remover") { items.remove(i); refresh() }
            }
        }
        refresh()
    }
}
