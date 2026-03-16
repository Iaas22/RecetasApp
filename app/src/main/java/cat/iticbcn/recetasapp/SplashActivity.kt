package cat.iticbcn.recetasapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Cargar el layout del splash
        setContentView(R.layout.activity_splash)

        // Retardo de 2 segundos antes de pasar a MainActivity
        Handler(Looper.getMainLooper()).postDelayed({
            // Iniciar la actividad principal
            val intent = Intent(this@SplashActivity, LoginActivity::class.java)
            startActivity(intent)
            // Cerrar SplashActivity para que no se pueda volver atrás
            finish()
        }, 2000) // 2000 ms = 2 segundos
    }
}