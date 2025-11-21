package com.example.listview


import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import com.example.listview.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val listView = findViewById<ListView>(R.id.listView)
        // var nameList0 = listOf("name1","name2","name3") - нельзя добавить, только перезаписать
        val nameList = ArrayList<String>() // можно добавлять элементы
        nameList.add("Серега")
        nameList.add("Леха")
        nameList.add("Андрей")
        nameList.add("Хряк")
        nameList.add("Артём")
        nameList.add("Артур")
        nameList[0] = "Дундук"
        nameList.removeAt(1)

        // listView.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, nameList)

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, nameList)
        listView.adapter = adapter

        listView.setOnItemClickListener { parent, view, position, id ->
            Toast.makeText(this, "Зачем ты нажал на \"${nameList[position]}\"?", Toast.LENGTH_SHORT)
                .show()
        }

    }
}