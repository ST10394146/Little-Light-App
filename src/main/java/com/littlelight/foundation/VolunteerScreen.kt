import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.runtime.*
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.launch
import androidx.compose.ui.platform.LocalContext
import android.widget.Toast

@Composable
fun VolunteerScreen() {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var availability by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var showThankYou by remember { mutableStateOf(false) }
    var isSubmitting by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFBF0))
            .padding(20.dp)
    ) {

        item {
            Text(
                "Become a Volunteer",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF333333),
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        item {
            Text(
                "Join us in making a difference. Sign up to volunteer with Little Light Foundation and help empower underprivileged children!",
                fontSize = 16.sp,
                lineHeight = 22.sp,
                color = Color(0xFF666666),
                modifier = Modifier.padding(bottom = 24.dp)
            )
        }

        item {
            if (showThankYou) {
                VolunteerThankYou(
                    onReset = {
                        showThankYou = false
                        // Reset all form fields
                        fullName = ""
                        email = ""
                        phone = ""
                        availability = ""
                        message = ""
                    }
                )
            } else {
                VolunteerForm(
                    fullName = fullName,
                    onFullNameChange = { fullName = it },
                    email = email,
                    onEmailChange = { email = it },
                    phone = phone,
                    onPhoneChange = { phone = it },
                    availability = availability,
                    onAvailabilityChange = { availability = it },
                    message = message,
                    onMessageChange = { message = it },
                    isSubmitting = isSubmitting,
                    onSubmit = {
                        if (fullName.isNotBlank() && email.isNotBlank() && phone.isNotBlank() &&
                            availability.isNotBlank() && message.isNotBlank()) {

                            isSubmitting = true

                            coroutineScope.launch {
                                try {
                                    submitVolunteerRequest(
                                        fullName = fullName,
                                        email = email,
                                        phone = phone,
                                        availability = availability,
                                        message = message,
                                        onSuccess = {
                                            isSubmitting = false
                                            showThankYou = true
                                            Toast.makeText(context, "Application submitted successfully!", Toast.LENGTH_SHORT).show()
                                        },
                                        onError = { error ->
                                            isSubmitting = false
                                            Toast.makeText(context, "Error: $error", Toast.LENGTH_LONG).show()
                                        }
                                    )
                                } catch (e: Exception) {
                                    isSubmitting = false
                                    Toast.makeText(context, "Error submitting application", Toast.LENGTH_LONG).show()
                                }
                            }
                        } else {
                            Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                        }
                    }
                )
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFF5F5F5)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        "Ways to Help",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF333333),
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    VolunteerOpportunity(
                        icon = Icons.Default.Restaurant,
                        title = "Food Service",
                        description = "Help serve meals at our community feeding programs"
                    )

                    VolunteerOpportunity(
                        icon = Icons.Default.School,
                        title = "Education Support",
                        description = "Assist with tutoring and educational activities"
                    )

                    VolunteerOpportunity(
                        icon = Icons.Default.Event,
                        title = "Event Organization",
                        description = "Help organize and coordinate community events"
                    )

                    VolunteerOpportunity(
                        icon = Icons.Default.Build,
                        title = "Skills Training",
                        description = "Share your professional skills with our beneficiaries"
                    )
                }
            }
        }
    }
}

@Composable
fun VolunteerForm(
    fullName: String,
    onFullNameChange: (String) -> Unit,
    email: String,
    onEmailChange: (String) -> Unit,
    phone: String,
    onPhoneChange: (String) -> Unit,
    availability: String,
    onAvailabilityChange: (String) -> Unit,
    message: String,
    onMessageChange: (String) -> Unit,
    isSubmitting: Boolean,
    onSubmit: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            OutlinedTextField(
                value = fullName,
                onValueChange = onFullNameChange,
                label = { Text("Full Name") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                enabled = !isSubmitting,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFFFA500),
                    focusedLabelColor = Color(0xFFFFA500)
                )
            )

            OutlinedTextField(
                value = email,
                onValueChange = onEmailChange,
                label = { Text("Email") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                enabled = !isSubmitting,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFFFA500),
                    focusedLabelColor = Color(0xFFFFA500)
                )
            )

            OutlinedTextField(
                value = phone,
                onValueChange = onPhoneChange,
                label = { Text("Phone Number") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                enabled = !isSubmitting,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFFFA500),
                    focusedLabelColor = Color(0xFFFFA500)
                )
            )

            OutlinedTextField(
                value = availability,
                onValueChange = onAvailabilityChange,
                label = { Text("Availability (e.g., Weekends)") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                enabled = !isSubmitting,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFFFA500),
                    focusedLabelColor = Color(0xFFFFA500)
                )
            )

            OutlinedTextField(
                value = message,
                onValueChange = onMessageChange,
                label = { Text("Why do you want to volunteer?") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .padding(bottom = 16.dp),
                maxLines = 4,
                enabled = !isSubmitting,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFFFA500),
                    focusedLabelColor = Color(0xFFFFA500)
                )
            )

            Button(
                onClick = onSubmit,
                modifier = Modifier.fillMaxWidth(),
                enabled = !isSubmitting,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isSubmitting) Color(0xFFCCCCCC) else Color(0xFFFFA500),
                    disabledContainerColor = Color(0xFFCCCCCC)
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = if (isSubmitting) "Submitting..." else "Submit Application",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
fun VolunteerThankYou(onReset: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                Icons.Default.VolunteerActivism,
                contentDescription = "Thank you",
                tint = Color(0xFFFFA500),
                modifier = Modifier.size(64.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                "Thank you for applying!",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF333333),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                "We appreciate your willingness to help. Our team will review your application and get back to you soon with next steps.",
                fontSize = 16.sp,
                lineHeight = 22.sp,
                color = Color(0xFF666666),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onReset,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFA500)
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Submit Another Application", color = Color.White)
            }
        }
    }
}

@Composable
fun VolunteerOpportunity(
    icon: ImageVector,
    title: String,
    description: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            icon,
            contentDescription = title,
            tint = Color(0xFFFFA500),
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF333333)
            )
            Text(
                description,
                fontSize = 14.sp,
                color = Color(0xFF666666)
            )
        }
    }
}

// Firebase function to submit volunteer request
fun submitVolunteerRequest(
    fullName: String,
    email: String,
    phone: String,
    availability: String,
    message: String,
    onSuccess: () -> Unit,
    onError: (String) -> Unit
) {
    val database = FirebaseDatabase.getInstance()
    val volunteerRef = database.getReference("volunteerRequests")

    // Create a unique key for this request
    val requestId = volunteerRef.push().key

    if (requestId != null) {
        val volunteerRequest = hashMapOf(
            "id" to requestId,
            "fullName" to fullName,
            "email" to email,
            "phone" to phone,
            "availability" to availability,
            "message" to message,
            "timestamp" to System.currentTimeMillis(),
            "status" to "pending" // You can use this to track application status
        )

        volunteerRef.child(requestId).setValue(volunteerRequest)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { exception ->
                onError(exception.message ?: "Unknown error occurred")
            }
    } else {
        onError("Failed to generate request ID")
    }
}