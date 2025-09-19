import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.filled.WbSunny


@Composable
fun AboutScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFAF0))
            .padding(20.dp)
    ) {


        item {
            Spacer(modifier = Modifier.height(20.dp))
        }

        item {
            Text(
                "About Us",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2F2F2F),
                modifier = Modifier.padding(bottom = 24.dp)
            )
        }

        item {
            AboutSection(
                title = "Our Mission",
                content = "At Little Light Foundation, our mission is to bring hope and help to underprivileged children and families through food, education, and support."
            )
        }

        item {
            AboutSection(
                title = "Our Vision",
                content = "We envision a world where every child has the opportunity to thrive — where compassion lights the way for communities in need."
            )
        }

        item {
            AboutSection(
                title = "What We Do",
                content = "We provide meals, educational support, mentorship programs, and emotional care to vulnerable children. Our dedicated volunteers and donors make this possible."
            )
        }
    }
}

@Composable
fun AboutSection(title: String, content: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFFFF0)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFFA500),
                modifier = Modifier.padding(bottom = 12.dp)
            )
            Text(
                content,
                fontSize = 16.sp,
                lineHeight = 24.sp,
                color = Color(0xFF2F2F2F)
            )
        }
    }
}