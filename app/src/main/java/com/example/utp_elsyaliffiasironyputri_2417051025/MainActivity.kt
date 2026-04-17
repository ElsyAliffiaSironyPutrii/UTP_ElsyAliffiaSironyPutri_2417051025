package com.example.utp_elsyaliffiasironyputri_2417051025

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.model.model.StudySource
import com.example.utp_elsyaliffiasironyputri_2417051025.StudySource
import com.example.utp_elsyaliffiasironyputri_2417051025.ui.theme.UTP_ElsyAliffiaSironyPutri_2417051025Theme
import com.utp_elsyaliffiasironyputri_2417051025.model.Study

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UTP_ElsyAliffiaSironyPutri_2417051025Theme {
                DafterStudyScreen()
                }
            }
        }
    }


@Composable
fun DafterStudyScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState(0))
            .padding(24.dp)
    ) {
        StudySource.dummyStudy.forEach { study ->
            DetailScreen(study = study)
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun DetailScreen(study: Study) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Image(
            painter = painterResource(id = study.ImageRes),
            contentDescription = study.nama,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = study.nama,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = study.deskripsi,
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tandai Sudah Selesai")
        }
    }
}
@Preview(showBackground = true)
@Composable
fun DaftarStudyScreen() {
    UTP_ElsyAliffiaSironyPutri_2417051025Theme {
        DafterStudyScreen()
    }
}