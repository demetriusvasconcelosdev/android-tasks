package dev.study.androidtasks.data
import dev.study.androidtasks.domain.*
import android.content.SharedPreferences
import org.json.JSONArray
import org.json.JSONObject

class TaskStore(private val prefs: SharedPreferences) {
    fun read(): TaskList {
        val array = JSONArray(prefs.getString("list","[]"))
        return TaskList(MutableList(array.length()) { i ->
            val row = array.getJSONObject(i)
            Task(row.getString("name"), row.getBoolean("done"))
        })
    }
    fun save(items: TaskList) {
        val rows = JSONArray()
        for (i in 0 until items.size) {
            rows.put(JSONObject().put("name",items[i].name).put("done",items[i].done))
        }
        prefs.edit().putString("list",rows.toString()).apply()
    }
}
