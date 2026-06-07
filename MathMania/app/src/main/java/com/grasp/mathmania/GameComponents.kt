package com.grasp.mathmania

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun TextForQuestion(text: String){

    Text(
        text = text,
        fontSize = 24.sp,
        color = Color.White,
        textAlign = TextAlign.Center,
        modifier = Modifier
            .background(color = colorResource(R.color.blue), shape = RoundedCornerShape(20.dp))
            .size(300.dp,75.dp)
            .wrapContentSize()

    )
}

@Composable
fun TextFieldForAnswer(text: MutableState<String>){
    TextField(
        value = text.value,
        onValueChange = { text.value = it },
        label = { Text("Enter Answer") },
        colors = TextFieldDefaults.colors(
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            focusedContainerColor = colorResource(id = R.color.blue),
            unfocusedContainerColor = colorResource(id = R.color.blue),
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            cursorColor = Color.White,
            focusedLabelColor = Color.White,
            unfocusedLabelColor = Color.White
        ),
        modifier = Modifier.size(300.dp,75.dp),
        textStyle = TextStyle(fontSize = 24.sp, textAlign = TextAlign.Center),
        shape = RoundedCornerShape(20.dp),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)

    )

}


@Composable
fun ButtonOkNext(buttonText: String, myOnClick: () -> Unit, isEnabled: Boolean) {
    Button(
        onClick = myOnClick,
        enabled = isEnabled,
        modifier = Modifier.width(150.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.White
        ),
        shape = RoundedCornerShape(5.dp),
        border = BorderStroke(2.dp, colorResource(R.color.blue))
    ){
        Text(text = buttonText, fontSize = 24.sp, color = colorResource(R.color.blue))
    }

}