import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.google.firebase.database.FirebaseDatabase
import android.widget.Toast

// Data class for donation
data class Donation(
    val id: String = "",
    val donorName: String = "",
    val donorEmail: String = "",
    val amount: String = "",
    val paymentMethod: String = "",
    val cardInfo: CardInfo? = null,
    val status: String = "pending",
    val timestamp: Long = System.currentTimeMillis()
)

data class CardInfo(
    val cardNumber: String = "",
    val expiryDate: String = "",
    val cvc: String = ""
)

@Composable
fun DonateScreen() {
    var donorName by remember { mutableStateOf("") }
    var donorEmail by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var selectedPaymentMethod by remember { mutableStateOf("Credit Card") }
    var cardNumber by remember { mutableStateOf("") }
    var expiryDate by remember { mutableStateOf("") }
    var cvc by remember { mutableStateOf("") }
    var showThankYou by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val database = FirebaseDatabase.getInstance()
    val donationsRef = database.getReference("donations")

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFBF0))
            .padding(20.dp)
    ) {

        item {
            Text(
                "Donation",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF333333),
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        item {
            Text(
                "Your donation can help provide essential resources and support to underprivileged children. Every contribution, big and small, makes a difference. Complete the form below to make your donation. Thank you for your support!",
                fontSize = 16.sp,
                lineHeight = 22.sp,
                color = Color(0xFF666666),
                modifier = Modifier.padding(bottom = 24.dp)
            )
        }

        item {
            if (showThankYou) {
                DonationThankYou(
                    onReset = { showThankYou = false }
                )
            } else {
                DonationForm(
                    donorName = donorName,
                    onDonorNameChange = { donorName = it },
                    donorEmail = donorEmail,
                    onDonorEmailChange = { donorEmail = it },
                    amount = amount,
                    onAmountChange = { amount = it },
                    selectedPaymentMethod = selectedPaymentMethod,
                    onPaymentMethodChange = { selectedPaymentMethod = it },
                    cardNumber = cardNumber,
                    onCardNumberChange = { cardNumber = it },
                    expiryDate = expiryDate,
                    onExpiryDateChange = { expiryDate = it },
                    cvc = cvc,
                    onCvcChange = { cvc = it },
                    isLoading = isLoading,
                    onDonate = {
                        if (donorName.isNotBlank() && donorEmail.isNotBlank() && amount.isNotBlank()) {
                            isLoading = true

                            // Generate unique ID for the donation
                            val donationId = donationsRef.push().key ?: ""

                            // Create card info only if credit card is selected
                            val cardInfo = if (selectedPaymentMethod == "Credit Card") {
                                CardInfo(
                                    cardNumber = cardNumber,
                                    expiryDate = expiryDate,
                                    cvc = cvc
                                )
                            } else null

                            // Create donation object
                            val donation = Donation(
                                id = donationId,
                                donorName = donorName,
                                donorEmail = donorEmail,
                                amount = amount,
                                paymentMethod = selectedPaymentMethod.lowercase(),
                                cardInfo = cardInfo,
                                status = "pending",
                                timestamp = System.currentTimeMillis()
                            )

                            // Save to Firebase
                            donationsRef.child(donationId).setValue(donation)
                                .addOnSuccessListener {
                                    isLoading = false
                                    showThankYou = true

                                    // Reset form
                                    donorName = ""
                                    donorEmail = ""
                                    amount = ""
                                    cardNumber = ""
                                    expiryDate = ""
                                    cvc = ""

                                    Toast.makeText(context, "Donation submitted successfully!", Toast.LENGTH_SHORT).show()
                                }
                                .addOnFailureListener { exception ->
                                    isLoading = false
                                    Toast.makeText(context, "Failed to submit donation: ${exception.message}", Toast.LENGTH_LONG).show()
                                }
                        } else {
                            Toast.makeText(context, "Please fill in all required fields", Toast.LENGTH_SHORT).show()
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun DonationForm(
    donorName: String,
    onDonorNameChange: (String) -> Unit,
    donorEmail: String,
    onDonorEmailChange: (String) -> Unit,
    amount: String,
    onAmountChange: (String) -> Unit,
    selectedPaymentMethod: String,
    onPaymentMethodChange: (String) -> Unit,
    cardNumber: String,
    onCardNumberChange: (String) -> Unit,
    expiryDate: String,
    onExpiryDateChange: (String) -> Unit,
    cvc: String,
    onCvcChange: (String) -> Unit,
    isLoading: Boolean,
    onDonate: () -> Unit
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
                value = donorName,
                onValueChange = onDonorNameChange,
                label = { Text("Name *") },
                enabled = !isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFFFA500),
                    focusedLabelColor = Color(0xFFFFA500)
                )
            )

            OutlinedTextField(
                value = donorEmail,
                onValueChange = onDonorEmailChange,
                label = { Text("Email *") },
                enabled = !isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFFFA500),
                    focusedLabelColor = Color(0xFFFFA500)
                )
            )

            OutlinedTextField(
                value = amount,
                onValueChange = onAmountChange,
                label = { Text("Amount (e.g. R100) *") },
                enabled = !isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFFFA500),
                    focusedLabelColor = Color(0xFFFFA500)
                )
            )

            Text(
                "Payment Method",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF333333),
                modifier = Modifier.padding(bottom = 12.dp)
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(bottom = 16.dp)
            ) {
                PaymentMethodButton(
                    text = "Credit Card",
                    isSelected = selectedPaymentMethod == "Credit Card",
                    enabled = !isLoading,
                    onClick = { onPaymentMethodChange("Credit Card") },
                    modifier = Modifier.weight(1f)
                )
                PaymentMethodButton(
                    text = "PayPal",
                    isSelected = selectedPaymentMethod == "PayPal",
                    enabled = !isLoading,
                    onClick = { onPaymentMethodChange("PayPal") },
                    modifier = Modifier.weight(1f)
                )
            }

            if (selectedPaymentMethod == "Credit Card") {
                Text(
                    "Card Information",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF333333),
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                OutlinedTextField(
                    value = cardNumber,
                    onValueChange = onCardNumberChange,
                    label = { Text("Card Number") },
                    enabled = !isLoading,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFFFFA500),
                        focusedLabelColor = Color(0xFFFFA500)
                    )
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.padding(bottom = 16.dp)
                ) {
                    OutlinedTextField(
                        value = expiryDate,
                        onValueChange = onExpiryDateChange,
                        label = { Text("MM / YY") },
                        enabled = !isLoading,
                        modifier = Modifier.weight(1f),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFFFFA500),
                            focusedLabelColor = Color(0xFFFFA500)
                        )
                    )

                    OutlinedTextField(
                        value = cvc,
                        onValueChange = onCvcChange,
                        label = { Text("CVC") },
                        enabled = !isLoading,
                        modifier = Modifier.weight(1f),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFFFFA500),
                            focusedLabelColor = Color(0xFFFFA500)
                        )
                    )
                }
            }

            Button(
                onClick = onDonate,
                enabled = !isLoading,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFA500)
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    if (isLoading) "Processing..." else "Donate",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
        }
    }
}

@Composable
fun PaymentMethodButton(
    text: String,
    isSelected: Boolean,
    enabled: Boolean = true,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) Color(0xFFFFA500) else Color.Transparent,
            contentColor = if (isSelected) Color.White else Color(0xFFFFA500)
        ),
        border = BorderStroke(1.dp, Color(0xFFFFA500)),
        shape = RoundedCornerShape(6.dp)
    ) {
        Text(
            text,
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
fun DonationThankYou(onReset: () -> Unit) {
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
                Icons.Default.Favorite,
                contentDescription = "Thank you",
                tint = Color(0xFFFFA500),
                modifier = Modifier.size(64.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                "Thank You!",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF333333),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                "Your generous donation has been submitted successfully and will make a real difference in the lives of underprivileged children. We truly appreciate your support!",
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
                Text("Make Another Donation", color = Color.White)
            }
        }
    }
}