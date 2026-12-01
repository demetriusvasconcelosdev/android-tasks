package dev.study.androidtasks

import android.app.Activity
import android.os.Bundle
import android.widget.*
import android.graphics.BitmapFactory
import org.json.JSONArray
import org.json.JSONObject
import java.net.URL
import java.net.URLEncoder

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
        val items = JSONArray(prefs.getString("list", "[]"))
        fun refresh() {
            prefs.edit().putString("list", items.toString()).apply()
            page.removeAllViews()
            label("Minhas tarefas")
            val title = field("Tarefa")
            action("Adicionar") {
                val name = title.text.toString().trim()
                if (name.isNotEmpty()) {
                    items.put(JSONObject().put("name", name).put("done", false))
                    refresh()
                }
            }
            for (i in 0 until items.length()) {
                val item = items.getJSONObject(i)
                page.addView(CheckBox(this).apply {
                    text = item.getString("name")
                    isChecked = item.getBoolean("done")
                    setOnCheckedChangeListener { _, done -> item.put("done", done); refresh() }
                })
                action("Remover") { items.remove(i); refresh() }
            }
        }
        refresh()
    }
}
