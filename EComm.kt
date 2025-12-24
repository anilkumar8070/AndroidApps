package com.example.classassesment3.Rhea

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.classassesment3.Rhea.ui.theme.ClassAssesment3Theme

class EComm : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ClassAssesment3Theme {
                AppNav()
            }
        }
    }
}

@Composable
fun AppNav(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "p1"){
        composable("p1"){
            HomeDemo(navController)
        }
        composable("p2/{name}/{quantity}"){
            backStackEntry ->
            val name = backStackEntry.arguments?.getString("name")?:""
            val quantity = backStackEntry.arguments?.getString("quantity")?:""
            ResultDemo(navController,name,quantity)
        }

    }

}

@Composable
fun HomeDemo(navController: NavController){
    Column(modifier = Modifier
        .fillMaxSize()
        .fillMaxWidth().background(Color.Black)
        , verticalArrangement = Arrangement.Center
        , horizontalAlignment = Alignment.CenterHorizontally){
        Text(text = "E-Commerece" , modifier = Modifier.padding(16.dp),
            color = Color.White ,fontSize = 45.sp, fontFamily = FontFamily.Cursive)
        Spacer(modifier = Modifier.padding(16.dp))
        var context = LocalContext.current
        var name by remember { mutableStateOf("") }
        var quantity by remember { mutableStateOf("") }
        TextField(
            value = name,
            onValueChange ={name=it},
            label = {Text("Item-Name :")},
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Spacer(modifier = Modifier.padding(16.dp))
        TextField(
            value = quantity,
            onValueChange ={quantity=it},
            label = {Text("Quantity :")},
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Spacer(modifier = Modifier.padding(32.dp))
        Button(onClick = {
            if(quantity.toInt()>0){
                navController.navigate("p2/${name}/${quantity}")
            }else{
                Toast.makeText(context,"Please enter quantity greter than 0",
                    Toast.LENGTH_SHORT).show()
            }
        }) {
            Text("SUBMIT")
        }
    }
}


@Composable
fun ResultDemo(navController: NavController,name:String,quantity:String){
    Column(modifier = Modifier
        .fillMaxSize()
        .fillMaxWidth().background(Color.Black)
        , verticalArrangement = Arrangement.Center
        , horizontalAlignment = Alignment.CenterHorizontally){
        Text(text = "E-Commerece" , modifier = Modifier.padding(16.dp),fontSize = 45.sp,
            fontFamily = FontFamily.Cursive , color = Color.White)
        Spacer(modifier = Modifier.padding(36.dp))
        Text("Item name is $name" , color = Color.White,fontSize = 25.sp,
            fontFamily = FontFamily.Cursive)
        Text("Item quantity is $quantity" , color = Color.White ,
            fontSize = 25.sp,fontFamily = FontFamily.Cursive)
        Spacer(modifier = Modifier.padding(16.dp))
        Button(onClick = {
            navController.popBackStack()
        }) {
            Text("BACK")
        }

    }}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ClassAssesment3Theme {
        AppNav()
    }
}