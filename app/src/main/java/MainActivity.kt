package com.recipebook

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: RecipeAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var tvSavory: TextView
    private lateinit var tvSweet: TextView

    private val allRecipes = mutableListOf<Recipe>() // Keep all recipes for filtering
    private var currentFlavor: Flavor = Flavor.SAVORY // Default tab

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etDescription = findViewById<EditText>(R.id.etDescription)
        val btnAddSweet = findViewById<Button>(R.id.btnAddSweet)
        val btnAddSavory = findViewById<Button>(R.id.btnAddSavory)
        recyclerView = findViewById(R.id.recyclerView)
        tvSavory = findViewById(R.id.tvSavory)
        tvSweet = findViewById(R.id.tvSweet)

        adapter = RecipeAdapter(mutableListOf())
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        val itemTouchHelper = ItemTouchHelper(SwipeToDeleteCallback(adapter))
        itemTouchHelper.attachToRecyclerView(recyclerView)

        // Default tab
        setActiveTab(isSavory = true)

        // Switch between Savory and Sweet "folders"
        tvSavory.setOnClickListener {
            setActiveTab(isSavory = true)
            currentFlavor = Flavor.SAVORY
            updateRecyclerView()
        }

        tvSweet.setOnClickListener {
            setActiveTab(isSavory = false)
            currentFlavor = Flavor.SWEET
            updateRecyclerView()
        }

        // Add new recipe (Savory)
        btnAddSavory.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val desc = etDescription.text.toString().trim()
            if (title.isNotEmpty() && desc.isNotEmpty()) {
                val recipe = Recipe(title, desc, Flavor.SAVORY)
                allRecipes.add(recipe)
                if (currentFlavor == Flavor.SAVORY) adapter.addRecipe(recipe)
                etTitle.text.clear()
                etDescription.text.clear()
            }
        }

        // Add new recipe (Sweet)
        btnAddSweet.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val desc = etDescription.text.toString().trim()
            if (title.isNotEmpty() && desc.isNotEmpty()) {
                val recipe = Recipe(title, desc, Flavor.SWEET)
                allRecipes.add(recipe)
                if (currentFlavor == Flavor.SWEET) adapter.addRecipe(recipe)
                etTitle.text.clear()
                etDescription.text.clear()
            }
        }
    }

    // Highlights active tab
    private fun setActiveTab(isSavory: Boolean) {
        val highlightColor = getColor(R.color.purple_200)

        tvSavory.setTextColor(if (isSavory) Color.BLACK else Color.GRAY)
        tvSweet.setTextColor(if (!isSavory) Color.BLACK else Color.GRAY)

        // Adds light underline highlight for active tab
        tvSavory.setBackgroundColor(if (isSavory) highlightColor else Color.TRANSPARENT)
        tvSweet.setBackgroundColor(if (!isSavory) highlightColor else Color.TRANSPARENT)
    }

    private fun updateRecyclerView() {
        val filtered = allRecipes.filter { it.flavor == currentFlavor }
        adapter.replaceAll(filtered)
    }
}
