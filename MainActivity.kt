package com.example.classassessment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.classassessment.ui.theme.ClassAssessmentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ClassAssessmentTheme {
                Appreg()
            }
        }
    }
}


@Composable
fun Appreg(){

    Column(modifier = Modifier.fillMaxSize()
        .background(Color.White)
        .padding(0.dp),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center

        ){
        Text("Event Registration",
            color= Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth().padding(0.dp)
                .background(color = Color.Black)
                .padding(start = 80.dp),
            fontSize = 25.sp)

        Text("Tech Fest",
            color = Color.Black,
            fontSize = 22.sp,

            modifier = Modifier.padding(start = 15.dp, top = 20.dp)
        )

        Text("Anil",
            color = Color.Black,
            fontSize = 22.sp,

            modifier = Modifier.padding(start = 15.dp, top = 50.dp)
        )

        Text("12310767",
            color = Color.Black,
            fontSize = 22.sp,
            modifier = Modifier.padding(start = 15.dp, top = 10.dp)
        )

        //Profile of candidate

        var event by remember { mutableStateOf("")}

        TextField(value = event, onValueChange = {event=it},
            label ={ Text("Enter Event Day :")}
            , modifier = Modifier.fillMaxWidth()
                .padding(top = 300.dp,start = 20.dp, end = 20.dp)
        )


            Button(onClick = {},
            modifier = Modifier.fillMaxWidth()
                .padding(top = 30.dp,start = 20.dp, end = 20.dp)) {
            Text("Register Now")
        }
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ClassAssessmentTheme {
        Appreg()
    }
}
