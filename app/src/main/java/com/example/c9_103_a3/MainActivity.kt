package com.example.c9_103_a3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.c9_103_a3.ui.theme.C9103A3Theme
import java.time.LocalTime
import java.time.format.DateTimeFormatter

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Challenge 1
            C9103A3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RestaurantScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// Challenge 1 SESSION 3
@Composable
fun RestaurantScreen(modifier: Modifier = Modifier) {

    // CHALLENGE 2 SESSION 3
    // ARRAY
    val vipCustomers = remember { arrayOf("Paola", "Wendell", "Claudia", "Alejandro", "Sofia") }
    // QUEUE AND STACK
    val waitingList = remember { mutableStateListOf<String>() }
    val seatedHistory = remember { mutableStateListOf<String>() }
    // STATE VARIABLES
    var customerName by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("¡Welcome to restaurant!") }
    // MAP — Challenge 5 Session 3
    val customersTime = remember { mutableStateMapOf<String, String>() }

    // CHALLENGE 3
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Challenge 4
        Text(
            text = "Restaurant Waiting List",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(modifier = Modifier.height(12.dp))

        // CHALLENGE 5 SESSION 3
        OutlinedTextField(
            value = customerName,
            onValueChange = { customerName = it },
            label = { Text("Customer name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (customerName.isNotBlank()) {
                    val newCustomer = customerName
                    val currentTime = LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm a"))

                    waitingList.add(customerName)
                    customersTime[newCustomer] = currentTime
                    message = "$customerName added to waiting list"
                    customerName = ""
                } else {
                    message = "Please enter a name"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Customer")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // CHALLENGE 6 SESSION 3
        Button(
            onClick = {
                val currentTime = LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm a"))

                vipCustomers.forEach { vipCustomer ->
                    waitingList.add(vipCustomer)
                    customersTime[vipCustomer] = currentTime
                }

                message = "VIP customers added at $currentTime"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Load VIP Customers")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // CHALLENGE 7 SESSION 3
        Button(
            onClick = {
                if (waitingList.isNotEmpty()) {
                    val nextCustomer = waitingList.removeAt(0)
                    message = "$nextCustomer is now seated"
                } else {
                    message = "No customers in line"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Seat Next Customer")
        }

        // CHALLENGE 1 SESSION 4
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Message: $message")

        Spacer(modifier = Modifier.height(16.dp))

        // CHALLENGE 2 & 3 SESSION 4
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(text = "Waiting List (Queue)")
                Spacer(modifier = Modifier.height(8.dp))

                if (waitingList.isEmpty()) {
                    Text(text = "No customers waiting")
                } else {
                    waitingList.forEachIndexed { index, customer ->
                        val arrivalTime = customersTime[customer] ?: "Unknown"
                        Text(text = "${index + 1}. $customer - Arrived at: $arrivalTime")
                    }
                }
            }
        }

        // CHALLENGE 4 & 5 SESSION 4
        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(text = "Seated History (Stack)")
                Spacer(modifier = Modifier.height(8.dp))

                if (seatedHistory.isEmpty()) {
                    Text(text = "No customers seated yet")
                } else {
                    seatedHistory.reversed().forEach { customer ->
                        Text(text = "- $customer")
                    }
                }
            }
        }

    }
}

// Challenge 1
@Preview(showBackground = true)
@Composable
fun RestaurantScreenPreview() {
    C9103A3Theme {
        RestaurantScreen()
    }
}