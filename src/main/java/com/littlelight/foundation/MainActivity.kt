package com.littlelight.foundation

import AboutScreen
import ContactScreen
import DonateScreen
import EventsScreen
import ProgrammesScreen
import VolunteerScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// Add these navigation imports
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LittleLightTheme {
                LittleLightApp()
            }
        }
    }
}

@Composable
fun LittleLightTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Color(0xFFFFA500), // Orange/Gold primary color to match web
            secondary = Color(0xFFF5F5DC), // Beige/Light cream
            background = Color(0xFFFFFAF0), // Floral white background
            surface = Color(0xFFFFFFF0), // Ivory surface
            onPrimary = Color.White,
            onSecondary = Color(0xFF2F2F2F),
            onBackground = Color(0xFF2F2F2F),
            onSurface = Color(0xFF2F2F2F)
        ),
        content = content
    )
}

// Shared Header Component
@Composable
fun SharedHeader() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFFFF0)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(0.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Sun icon - simpler design
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(Color(0xFFFFA500), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.WbSunny,
                    contentDescription = "Sun",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                "Little Light",
                color = Color(0xFF2F2F2F),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LittleLightApp() {
    val navController = rememberNavController()

    Scaffold(
        topBar = { SharedHeader() }, // Add shared header to top bar
        bottomBar = { BottomNavigationBar(navController) }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("home") { HomeScreen(navController) }
            composable("about") { AboutScreen() }
            composable("programmes") { ProgrammesScreen() }
            composable("events") { EventsScreen() }
            composable("contact") { ContactScreen() }
            composable("donate") { DonateScreen() }
            composable("volunteer") { VolunteerScreen() }
        }
    }
}

@Composable
fun BottomNavigationBar(navController: NavController) {
    val items = listOf(
        BottomNavItem("home", "Home", Icons.Default.Home),
        BottomNavItem("about", "About", Icons.Default.Info),
        BottomNavItem("programmes", "Programs", Icons.Default.School),
        BottomNavItem("events", "Events", Icons.Default.Event),
        BottomNavItem("contact", "Contact", Icons.Default.Phone)
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar(
        containerColor = Color(0xFFFFFAF0),
        tonalElevation = 2.dp
    ) {
        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label, fontSize = 10.sp) },
                selected = currentRoute == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.startDestinationId)
                        launchSingleTop = true
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color(0xFFFFA500),
                    selectedTextColor = Color(0xFFFFA500),
                    unselectedIconColor = Color(0xFF8B8B8B),
                    unselectedTextColor = Color(0xFF8B8B8B)
                )
            )
        }
    }
}

data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)

@Composable
fun HomeScreen(navController: NavController) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFAF0))
    ) {
        // Removed header from here since it's now in the top bar
        item {
            // Hero Section with Background Image
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp) // Fixed height for better image display
            ) {

                Image(
                    painter = painterResource(id = R.drawable.hero), // This assumes hero.jpeg is renamed to hero.jpg and placed in res/drawable
                    contentDescription = "Hero Background",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                // Semi-transparent overlay for better text readability
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.3f))
                )

                // Content over the image
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(24.dp)
                    ) {
                        Text(
                            "Bringing Hope to Children",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White, // Changed to white for better contrast
                            textAlign = TextAlign.Center,
                            lineHeight = 34.sp
                        )

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Button(
                                onClick = { navController.navigate("donate") },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFFFA500)
                                ),
                                shape = RoundedCornerShape(6.dp),
                                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                            ) {
                                Text(
                                    "Donate Now",
                                    color = Color.White,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }

                            OutlinedButton(
                                onClick = { navController.navigate("volunteer") },
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = Color(0xFFFFA500)
                                ),
                                border = BorderStroke(1.dp, Color(0xFFFFA500)),
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    "Become Volunteer",
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
        }

        item {
            // Info Cards - Clean and minimal
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                InfoCard("500", "meals served")
                InfoCard("100", "kids helped")
            }
        }

        item {
            // Testimonial Section - More web-like styling
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFFFF0)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                shape = RoundedCornerShape(8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Smiling woman image
                    Image(
                        painter = painterResource(id = R.drawable.smilling),
                        contentDescription = "Smiling woman testimonial",
                        modifier = Modifier
                            .height(60.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        contentScale = ContentScale.Fit
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        "\"The support from Little Light Foundation has been life-changing.\"",
                        fontSize = 16.sp,
                        color = Color(0xFF2F2F2F),
                        textAlign = TextAlign.Center,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                        lineHeight = 24.sp
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        "Registered Number: NPO-123–458",
                        fontSize = 12.sp,
                        color = Color(0xFF8B8B8B),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
fun InfoCard(number: String, description: String) {
    Card(
        modifier = Modifier
            .width(120.dp)
            .height(100.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFFFF0)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                number,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFFA500)
            )
            Text(
                description,
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                color = Color(0xFF2F2F2F)
            )
        }
    }
}