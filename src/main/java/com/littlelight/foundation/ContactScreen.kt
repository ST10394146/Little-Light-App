import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Schedule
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.runtime.*
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.launch
import androidx.compose.ui.platform.LocalContext
import android.widget.Toast

@Composable
fun ContactScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFAF0)) // Match main screen background
            .padding(20.dp)
    ) {
        item {
            Text(
                "Contact Us",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2F2F2F), // Match main screen text color
                modifier = Modifier.padding(bottom = 24.dp)
            )
        }

        item {
            ContactInfoCard(
                icon = Icons.Default.Phone,
                title = "Phone",
                info = "+27 11 123 4567",
                color = Color(0xFFFFA500) // Primary orange color
            )
        }

        item {
            ContactInfoCard(
                icon = Icons.Default.Email,
                title = "Email",
                info = "info@littlelightfoundation.org",
                color = Color(0xFFFFA500) // Primary orange color
            )
        }

        item {
            ContactInfoCard(
                icon = Icons.Default.LocationOn,
                title = "Address",
                info = "123 Hope Street\nJohannesburg, 2000\nSouth Africa",
                color = Color(0xFFFFA500) // Primary orange color
            )
        }

        item {
            ContactInfoCard(
                icon = Icons.Default.Schedule,
                title = "Office Hours",
                info = "Monday - Friday: 8:00 AM - 5:00 PM\nSaturday: 9:00 AM - 2:00 PM\nSunday: Closed",
                color = Color(0xFFFFA500) // Primary orange color
            )
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))

            Text(
                "Get In Touch",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2F2F2F), // Match main screen text color
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        item {
            ContactForm()
        }
    }
}

@Composable
fun ContactInfoCard(
    icon: ImageVector,
    title: String,
    info: String,
    color: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFFFF0) // Match main screen card color
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(8.dp) // Match main screen card shape
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(color, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    icon,
                    contentDescription = title,
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2F2F2F) // Match main screen text color
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    info,
                    fontSize = 14.sp,
                    color = Color(0xFF8B8B8B), // Match secondary text color from main screen
                    lineHeight = 18.sp
                )
            }
        }
    }
}

@Composable
fun ContactForm() {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var showThankYou by remember { mutableStateOf(false) }
    var isSubmitting by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFFFF0) // Match main screen card color
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp), // Match main screen elevation
        shape = RoundedCornerShape(8.dp) // Match main screen card shape
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            if (showThankYou) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        Icons.Default.CheckCircle,
                        contentDescription = "Success",
                        tint = Color(0xFFFFA500), // Primary orange color
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        "Thank you for your message!",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2F2F2F), // Match main screen text color
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "We'll get back to you soon.",
                        fontSize = 14.sp,
                        color = Color(0xFF8B8B8B), // Match secondary text color
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    TextButton(
                        onClick = {
                            showThankYou = false
                            // Reset form fields
                            name = ""
                            email = ""
                            message = ""
                        }
                    ) {
                        Text("Send Another Message", color = Color(0xFFFFA500)) // Primary orange color
                    }
                }
            } else {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Your Name") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    enabled = !isSubmitting,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFFFFA500), // Primary orange color
                        focusedLabelColor = Color(0xFFFFA500), // Primary orange color
                        unfocusedBorderColor = Color(0xFF8B8B8B), // Secondary text color
                        unfocusedLabelColor = Color(0xFF8B8B8B), // Secondary text color
                        focusedTextColor = Color(0xFF2F2F2F), // Main text color
                        unfocusedTextColor = Color(0xFF2F2F2F) // Main text color
                    )
                )

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email Address") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    enabled = !isSubmitting,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFFFFA500), // Primary orange color
                        focusedLabelColor = Color(0xFFFFA500), // Primary orange color
                        unfocusedBorderColor = Color(0xFF8B8B8B), // Secondary text color
                        unfocusedLabelColor = Color(0xFF8B8B8B), // Secondary text color
                        focusedTextColor = Color(0xFF2F2F2F), // Main text color
                        unfocusedTextColor = Color(0xFF2F2F2F) // Main text color
                    )
                )

                OutlinedTextField(
                    value = message,
                    onValueChange = { message = it },
                    label = { Text("Your Message") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .padding(bottom = 16.dp),
                    maxLines = 4,
                    enabled = !isSubmitting,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFFFFA500), // Primary orange color
                        focusedLabelColor = Color(0xFFFFA500), // Primary orange color
                        unfocusedBorderColor = Color(0xFF8B8B8B), // Secondary text color
                        unfocusedLabelColor = Color(0xFF8B8B8B), // Secondary text color
                        focusedTextColor = Color(0xFF2F2F2F), // Main text color
                        unfocusedTextColor = Color(0xFF2F2F2F) // Main text color
                    )
                )

                Button(
                    onClick = {
                        if (name.isNotBlank() && email.isNotBlank() && message.isNotBlank()) {
                            isSubmitting = true

                            coroutineScope.launch {
                                try {
                                    submitContactMessage(
                                        name = name,
                                        email = email,
                                        message = message,
                                        onSuccess = {
                                            isSubmitting = false
                                            showThankYou = true
                                            Toast.makeText(context, "Message sent successfully!", Toast.LENGTH_SHORT).show()
                                        },
                                        onError = { error ->
                                            isSubmitting = false
                                            Toast.makeText(context, "Error: $error", Toast.LENGTH_LONG).show()
                                        }
                                    )
                                } catch (e: Exception) {
                                    isSubmitting = false
                                    Toast.makeText(context, "Error sending message", Toast.LENGTH_LONG).show()
                                }
                            }
                        } else {
                            Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !isSubmitting,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSubmitting) Color(0xFFCCCCCC) else Color(0xFFFFA500),
                        disabledContainerColor = Color(0xFFCCCCCC)
                    ),
                    shape = RoundedCornerShape(6.dp), // Match main screen button shape
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp) // Match main screen button elevation
                ) {
                    Text(
                        text = if (isSubmitting) "Sending..." else "Send Message",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium, // Match main screen button text weight
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }
            }
        }
    }
}

// Firebase function to submit contact message
fun submitContactMessage(
    name: String,
    email: String,
    message: String,
    onSuccess: () -> Unit,
    onError: (String) -> Unit
) {
    val database = FirebaseDatabase.getInstance()
    val contactRef = database.getReference("contactMessages")

    // Create a unique key for this message
    val messageId = contactRef.push().key

    if (messageId != null) {
        val contactMessage = hashMapOf(
            "id" to messageId,
            "name" to name,
            "email" to email,
            "message" to message,
            "timestamp" to System.currentTimeMillis(),
            "status" to "unread", // You can use this to track if the message has been read
            "dateCreated" to java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(java.util.Date())
        )

        contactRef.child(messageId).setValue(contactMessage)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { exception ->
                onError(exception.message ?: "Unknown error occurred")
            }
    } else {
        onError("Failed to generate message ID")
    }
}