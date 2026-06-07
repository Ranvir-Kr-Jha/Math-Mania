package com.grasp.mathmania

import android.annotation.SuppressLint
import android.app.Activity
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.accompanist.systemuicontroller.rememberSystemUiController

@SuppressLint("ContextCastToActivity")
@Composable
fun ResultPage(navController: NavController, score: Int){

    val systemUIController = rememberSystemUiController()
    systemUIController.setStatusBarColor(
        color = colorResource(id = R.color.ice_blue)
    )

    val myContext = LocalContext.current as Activity

    Column(
        modifier = Modifier
            .fillMaxSize()
            .paint(
                painter = painterResource(R.drawable.third_screen),
                contentScale = ContentScale.FillBounds
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(80.dp))

        Image(
            painter = painterResource(id = R.drawable.game_over),
            contentDescription = "Game Over Icon",
            modifier = Modifier.size(700.dp, 300.dp),
            contentScale = ContentScale.Fit
//            tint = Color.Unspecified
        )
//        Text(text="Congraturlations", fontSize = 24.sp, color = Color.White, fontWeight = FontWeight.Bold)

//        Spacer(modifier = Modifier.height(30.dp))

        Text(text="Your Score is $score", fontSize = 24.sp, color = colorResource(R.color.ice_blue), fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(80.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ){

            Button(
                onClick = {
//                    navController.navigate("LandingPage")
                    navController.popBackStack(route = "LandingPage", inclusive = false)

                },
                modifier = Modifier.size(150.dp, 60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(2.dp, color = colorResource(id = R.color.ice_blue))
            ) {

                Text(text = "Play Again", fontSize = 20.sp, color = colorResource(id = R.color.blue))

            }

            Button(
                onClick = {

                    myContext.finish()

                },
                modifier = Modifier.size(150.dp, 60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(2.dp, color = colorResource(id = R.color.ice_blue))
            ) {

                Text(text = "Exit", fontSize = 20.sp, color = colorResource(id = R.color.blue))

            }
        }


        Spacer(modifier = Modifier.height(50.dp))

        Icon(
            painter = painterResource(id = R.drawable.trophy_icon),
            contentDescription = "Trophy Icon",
            modifier = Modifier.size(150.dp),
            tint = Color.Unspecified
        )

    }

}