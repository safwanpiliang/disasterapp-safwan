package com.example.safwandisasterapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.safwandisasterapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapterDisaster = DisasterAdapter(generateDummyDisasterData()) { disaster ->
            Toast.makeText(this, "Anda memilih ${disaster.nameDisaster}", Toast.LENGTH_SHORT).show()
        }

        binding.rvDisaster.apply {
            layoutManager = GridLayoutManager(this@MainActivity, 2)
            adapter = adapterDisaster
            addItemDecoration(GridSpacingItemDecoration(spacing = 16))
        }
    }

    private fun generateDummyDisasterData(): List<Disaster> = listOf(
        // Bencana Alam
        Disaster("Gempa Bumi", "Alam", "Padang"),
        Disaster("Tsunami", "Alam", "Aceh"),
        Disaster("Gunung Meletus", "Alam", "Yogyakarta"),
        Disaster("Banjir", "Alam", "Jakarta"),
        Disaster("Kebakaran Hutan", "Alam", "Riau"),
        Disaster("Tanah Longsor", "Alam", "Garut"),
        Disaster("Kekeringan", "Alam", "Nusa Tenggara"),
        Disaster("Badai", "Alam", "Maluku"),

        // Bencana Buatan Manusia
        Disaster("Kecelakaan Industri", "Buatan Manusia", "Cilacap"),
        Disaster("Serangan Siber", "Buatan Manusia", "Global"),
        Disaster("Konflik Bersenjata", "Buatan Manusia", "—"),
        Disaster("Pencemaran Lingkungan", "Buatan Manusia", "Citarum"),
        Disaster("Kecelakaan Transportasi", "Buatan Manusia", "Nasional"),

        // Bencana Biologis
        Disaster("Pandemi", "Biologis", "Global"),
        Disaster("Wabah Penyakit", "Biologis", "Regional"),

        // Bencana Teknologi
        Disaster("Gangguan Listrik", "Teknologi", "Jawa-Bali"),
        Disaster("Kerusakan Satelit", "Teknologi", "Nasional")
    )
}