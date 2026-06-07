package com.grasp.mathmania

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.accompanist.systemuicontroller.rememberSystemUiController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LandingPage(navController: NavController) {

    val systemUIController = rememberSystemUiController()
    systemUIController.setStatusBarColor(
        color = colorResource(id = R.color.blue)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Math Mania", fontSize = 20.sp) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorResource(id = R.color.blue),
                    titleContentColor = Color.White
                )
            )
        },
        content = { paddingValues ->
            // Use a Column to stack the rows vertically
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .paint(
                        painter = painterResource(R.drawable.first_screen),
                        contentScale = ContentScale.FillBounds
                    ),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top // Centers the rows vertically
            ) {

                Spacer(modifier = Modifier.height(100.dp))

                // --- First Row: Addition and Subtraction ---
                Row(
                    modifier = Modifier.padding(bottom = 40.dp), // Space between top and bottom row
                    horizontalArrangement = Arrangement.spacedBy(20.dp) // Space between buttons
                ) {
                    // Addition Button
                    IconButton(
                        onClick = { navController.navigate("GamePage/add") },
                        modifier = Modifier.size(150.dp)
//                        colors = ButtonDefaults.buttonColors(containerColor = colorResource(id = R.color.ice_blue)),
//                        shape = RoundedCornerShape(20.dp),
//                        modifier = Modifier.size(160.dp, 100.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.add_icon),
                            contentDescription = "Addition Icon",
                            modifier = Modifier.size(120.dp),
                            tint = Color.Unspecified
                        )
                    }

                    // Subtraction Button
                    IconButton (
                        onClick = { navController.navigate("GamePage/sub") },
                        modifier = Modifier.size(150.dp)

                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.sub_icon),
                            contentDescription = "Subtraction Icon",
                            modifier = Modifier.size(120.dp),
                            tint = Color.Unspecified
                        )
                    }
                }

                // --- Second Row: Multiplication and Division ---
                Row(
                    horizontalArrangement = Arrangement.spacedBy(20.dp) // Space between buttons
                ) {
                    // Multiplication Button
                    IconButton(
                        onClick = { navController.navigate("GamePage/mul") },
                        modifier = Modifier.size(150.dp)

                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.mul_icon),
                            contentDescription = "Multiplication Icon",
                            modifier = Modifier.size(120.dp),
                            tint = Color.Unspecified
                        )
                    }

                    // Division Button
                    IconButton(
                        onClick = { navController.navigate("GamePage/div") },
                        modifier = Modifier.size(150.dp)

                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.div_icon),
                            contentDescription = "Division Icon",
                            modifier = Modifier.size(120.dp),
                            tint = Color.Unspecified
                        )
                    }
                }
            }
        }
    )
}