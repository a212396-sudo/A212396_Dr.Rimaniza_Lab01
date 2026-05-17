package com.example.a212396_rimaniza_lab1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HomePage()
        }
    }
}

@Composable
fun HomePage() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8F5E9))
    ) {

        //map
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1.2f)
        ) {
            Image(
                painter = painterResource(id = R.drawable.map),
                contentDescription = "Map Background",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // Search Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp, start = 20.dp, end = 20.dp)
                    .height(50.dp)
                    .clip(RoundedCornerShape(25.dp))
                    .background(Color.White),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text("🔍", fontSize = 18.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Search the plant name",
                        color = Color.Black,
                        fontSize = 14.sp
                    )
                }
            }
        }

        //info
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1.5f)
                .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                .background(Color.White)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                // header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Taman Negara", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Row {
                        Text("🌡️ 25%", fontSize = 13.sp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("💧 87%", fontSize = 13.sp)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                //pokok
                Row(horizontalArrangement = Arrangement.spacedBy(15.dp)) {
                    Butang("Planting Guide", Color(0xFFBCA17D))
                    Butang("Edible", Color(0xFF81C784))
                    Butang("Toxic", Color(0xFFBCA10D))
                    Butang("Function", Color(0xFFF06292))
                }

                Spacer(modifier = Modifier.height(24.dp))
                Text("Common plants in the area", fontWeight = FontWeight.SemiBold, color = Color.Gray)
                Spacer(modifier = Modifier.height(20.dp))

                // Plant List
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SimplePlantItem("Agathis", R.drawable.pokok1, Modifier.weight(1f))
                    SimplePlantItem("D. propinqua", R.drawable.pokok2, Modifier.weight(1f))
                    SimplePlantItem("S. selangorie", R.drawable.pokok3, Modifier.weight(1f))
                }
            }
        }

        //navigation bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFF5F5F5))
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Text("📍", fontSize = 27.sp)
            Text("❤️", fontSize = 24.sp)
            Text("🔄", fontSize = 24.sp)
        }
    }
}

@Composable
fun Butang(text: String, color: Color) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(color)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(text = text, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun SimplePlantItem(name: String, imageResId: Int, modifier: Modifier) {
    Column(modifier = modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(12.dp))
                .background(Color.LightGray)
        ) {
            Image(
                painter = painterResource(id = imageResId),
                contentDescription = name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = name, fontSize = 11.sp, maxLines = 1)
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    HomePage()
}