package com.example.app_presentation

import android.os.Bundle
import android.os.Message
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app_presentation.ui.theme.AppPresentationTheme
import java.time.format.TextStyle

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppPresentationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        "Stiven Jimenez",
                        "Injenieria Informatica",
                        "3177137379",
                        "eduarstiven.jimenez@gmail.com",
                        "stiven.k@gmail.com",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, message: String, tel: String, email: String, email1: String, modifier: Modifier = Modifier ) {
    val image = painterResource(R.drawable.android_logo)
    Column {

        Column(
            Modifier
                .padding(15.dp, top = 70.dp, end = 15.dp)
        ) {
            Image(
                painter = image,
                contentDescription = null,
                Modifier
                    .size(150.dp)
                    .align(alignment = Alignment.CenterHorizontally)
            )
            Text(
                text = name,
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .align(alignment = Alignment.CenterHorizontally)


            )
            Text(
                text = message,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                modifier = Modifier
                    .align(alignment = Alignment.CenterHorizontally)
            )
        }

        Column(
            modifier = Modifier
                .align(alignment = Alignment.CenterHorizontally)
                .padding(top = 90.dp, bottom = 30.dp)
        ) {
            Row {
                Icon(Icons.Rounded.Phone, contentDescription = "Localized description")
                Text(
                    text = tel,
                    Modifier
                        .padding( bottom = 10.dp, start = 10.dp)
                )
            }
           Row { Icon(Icons.Rounded.AccountCircle, contentDescription = "Localized description")
               Text(
                   text = email,
                   Modifier
                       .padding( bottom = 10.dp, start = 10.dp)
               ) }
            Row {
                Icon(Icons.Rounded.Email, contentDescription = "Localized description")
                Text(
                    text = email1,
                    Modifier
                        .padding( bottom = 10.dp, start = 10.dp)
                )
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AppPresentationTheme {
        Greeting(
            "Stiven Jimenez",
            "Injenieria Informatica",
            "3177137379",
            "eduarstiven.jimenez@gmail.com",
            "stiven.k@gmail.com",
        )
    }
}