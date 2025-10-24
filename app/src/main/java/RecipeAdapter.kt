package com.recipebook

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RecipeAdapter(private val recipes: MutableList<Recipe>) :
    RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecipeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recipe, parent, false)
        return RecipeViewHolder(view)
    }

    override fun onBindViewHolder(holder: RecipeViewHolder, position: Int) {
        val recipe = recipes[position]
        holder.bind(recipe)
    }

    override fun getItemCount(): Int = recipes.size

    // ✅ Add a new recipe
    fun addRecipe(recipe: Recipe) {
        recipes.add(recipe)
        notifyItemInserted(recipes.size - 1)
    }

    // ✅ Replace all recipes (used when switching tabs)
    fun replaceAll(newList: List<Recipe>) {
        recipes.clear()
        recipes.addAll(newList)
        notifyDataSetChanged()
    }

    // ✅ Remove a recipe by position (for swipe-to-delete)
    fun removeItem(position: Int) {
        if (position in recipes.indices) {
            recipes.removeAt(position)
            notifyItemRemoved(position)
        }
    }

    // --- ViewHolder ---
    inner class RecipeViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val tvRecipeTitle: TextView = view.findViewById(R.id.tvRecipeTitle)

        fun bind(recipe: Recipe) {
            tvRecipeTitle.text = recipe.title

            // ✅ On click: show recipe description in dialog
            itemView.setOnClickListener {
                AlertDialog.Builder(itemView.context)
                    .setTitle(recipe.title)
                    .setMessage(recipe.description)
                    .setPositiveButton("OK", null)
                    .show()
            }
        }
    }
}
