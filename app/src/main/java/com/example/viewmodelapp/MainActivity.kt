package com.example.viewmodelapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.viewmodelapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    /**
     * Il problema principale di un app è che i dati vengono resettati se l'activity viene rotata
     * quindi la soluzione è passare i dati al ViewModel per mantenerli in memoria.
     */


    lateinit var myViewmodel: MyViewModel
    lateinit var mainBinding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        mainBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(mainBinding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        /**
         * In sintesi,
         * questa riga di codice, crea o recupera l'istanza del mio ViewModel ed è legata al ciclo di vita dell app
         */
        myViewmodel = ViewModelProvider(this).get(MyViewModel::class.java)
        var count = myViewmodel.count

        /**
         * Uso direttamente il mainBinding per prendere le view tramite binding
         * e usare il metodo setOnClickListener per incrementare il contatore
         */
        mainBinding.btnCount.setOnClickListener {
            //aggiunge il count di uno al momento del click
            myViewmodel.increaseCount()
            //aggiorna il textview con il nuovo count
            mainBinding.textCount.text = myViewmodel.getUpdatedCount().toString()
        }
        /**
         * Riprendo il dato, così da poterlo salvare e recuperarlo in caso di rotazione
         * aggiornando il dato della textview con il nuovo count
         */
        mainBinding.textCount.text = myViewmodel.getUpdatedCount().toString()

        //Observe the LiveData
        myViewmodel.count.observe(this){
            onContentChanged()
        }

    }
}