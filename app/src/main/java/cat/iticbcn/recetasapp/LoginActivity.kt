package cat.iticbcn.recetasapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Asociamos el layout que creaste
        setContentView(R.layout.activity_login)
    }

    // Función que se llama al pulsar el botón "Ingresar"
    fun goToRecipes(view: View) {
        val intent = Intent(this, RecipesActivity::class.java)
        startActivity(intent)
    }
}