package com.example.ca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ca.ui.theme.CaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Amazon()
            }
        }
    }
}

@Composable
fun Amazon(){
    Column(modifier = Modifier.fillMaxSize().background(
            color = Color.White
        ).padding(0.dp),
        verticalArrangement = Arrangement.Top, horizontalAlignment = Alignment.CenterHorizontally)
    {
        Box(modifier = Modifier.fillMaxWidth(),contentAlignment=Alignment.Center){
            Image(painterResource(R.drawable.amazon),contentDescription="image",modifier = Modifier
            .size(280.dp)

            )
        }
        TextField(
            value = "Email or mobile number",
            onValueChange = {  },
            placeholder = { Text("Email or mobile number") },
            modifier = Modifier.fillMaxWidth(0.8f)
        )




        TextField(
            value = "Password",
            onValueChange = { },
            placeholder = { Text("Password") },
            modifier = Modifier.fillMaxWidth(0.8f)
        )
        Text(modifier=Modifier.align(Alignment.Start).padding(start= 45.dp),
            text= "Forgot Password?"
        )

        Spacer(modifier = Modifier.height(30.dp))


        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Yellow, contentColor = Color.Black),
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("Sign in", fontWeight = FontWeight.Bold, )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text= "Or"
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Yellow, contentColor = Color.Black),
            modifier = Modifier.fillMaxWidth(0.8f)
        ) {
            Text("Create your Amazon Account", fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(10.dp))


        Text(
            text= "Condition of Use- Privacy Notice"
        )






    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MaterialTheme {
        Amazon()
    }
}