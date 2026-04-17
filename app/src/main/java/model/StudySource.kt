package com.example.model.model
import com.example.utp_elsyaliffiasironyputri_2417051025.R
import com.utp_elsyaliffiasironyputri_2417051025.model.Study

object StudySource {
    val dummyStudy = listOf(
        Study(
            "Pemrograman Web",
            "Mendesain UI/UX web dan menghubungkan backend dengan database.",
            R.drawable.web
        ),
        Study("Logika", "Memahami gerbang logika, tabel kebenaran, dan algoritma dasar.",
            imageRes = R.drawable.logic
        ),
        Study("Dasar Pemrograman", "Memahami konsep pointer, array, dan struktur memori.", R.drawable.ddp),
        Study("Teknologi Aplikasi Mobile", "Mempelajari Jetpack Compose dan navigasi antar layar." , R.drawable.mobile),

    )
}

