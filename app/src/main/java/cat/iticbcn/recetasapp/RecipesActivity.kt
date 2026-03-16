package cat.iticbcn.recetasapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import cat.iticbcn.recetasapp.adapter.RecipeAdapter

class RecipesActivity : AppCompatActivity() {

    private lateinit var adapter: RecipeAdapter

    // Lista de ejemplo de recetas
    private val recipes = listOf(
        Recipe("Ensalada César", "Ensaladas"),
        Recipe("Pizza Margarita", "Pizza"),
        Recipe("Tarta de Manzana", "Postres"),
        Recipe("Sopa de Verduras", "Sopas"),
        Recipe("Paella", "Arroces"),
        Recipe("Brownie", "Postres"),
        Recipe("Hamburguesa", "Comida Rápida"),
        Recipe("Pasta Carbonara", "Pasta"),
        Recipe("Ensalada César", "Ensaladas"),
        Recipe("Pizza Margarita", "Pizza"),
        Recipe("Tarta de Manzana", "Postres"),
        Recipe("Sopa de Verduras", "Sopas"),
        Recipe("Paella", "Arroces"),
        Recipe("Brownie", "Postres"),
        Recipe("Hamburguesa", "Comida Rápida"),
        Recipe("Pasta Carbonara", "Pasta"),
        Recipe("Ensalada César", "Ensaladas"),
        Recipe("Pizza Margarita", "Pizza"),
        Recipe("Tarta de Manzana", "Postres"),
        Recipe("Sopa de Verduras", "Sopas"),
        Recipe("Paella", "Arroces"),
        Recipe("Brownie", "Postres"),
        Recipe("Hamburguesa", "Comida Rápida"),
        Recipe("Pasta Carbonara", "Pasta")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recipes)

        // Referencia al RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recipesRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Crear el adapter y asignarlo al RecyclerView
        adapter = RecipeAdapter(recipes)
        recyclerView.adapter = adapter
    }

    // Función opcional para filtrar por categoría
    fun filterByCategory(category: String) {
        val filtered = recipes.filter { it.category == category }
        adapter.filterList(filtered)
    }
}