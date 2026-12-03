package com.example.recyclerview

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class PatisseriesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_patisseries)

        val listePatisseries = listOf(
            Patisserie("Croissant", "Pur beurre, croustillant",
                8, R.drawable.croissant),
            Patisserie("Pain au chocolat", "Deux barres de chocolat",
                9, R.drawable.pain_chocolat),
            Patisserie("Msemen", "Au miel et au beurre",
                6, R.drawable.msemen),
            Patisserie("Cheesecake", "Coulis de fruits rouges",
                25, R.drawable.cheesecake),
            Patisserie("Muffin", "Myrtilles",
                12, R.drawable.muffin)
        )

        val rvPatisseries: RecyclerView = findViewById(R.id.rvPatisseries)
        rvPatisseries.layoutManager = LinearLayoutManager(this)
        rvPatisseries.adapter = PatisserieAdapter(listePatisseries) { patisserie ->
            val message = "${patisserie.nom} : ${patisserie.prix} DH"
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }
    }
}