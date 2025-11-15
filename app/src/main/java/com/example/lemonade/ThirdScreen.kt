package com.example.lemonade

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ThirdScreen(navigation: NavController = rememberNavController()){
    Scaffold(
        topBar = {
            //Importation de la fonction contenant le AppBar
            MyTopAppBar()

        }
    ) {
        //Création du contenu
        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            //Création du bouton image
            Box(
                modifier = Modifier
                    .size(250.dp)
                    .clip(RoundedCornerShape(10))
                    .background(Color(0xFF20B2AA)),

                contentAlignment = Alignment.Center

            ){
                Image(
                    painter = painterResource(R.drawable.lemon_drink),
                    contentDescription = stringResource(R.string.description_third_floor),
                    modifier = Modifier
                        .clickable(
                            true,
                            onClick = {
                                //Navigation vers la quatrième étape
                                navigation.navigate("fourthStep")
                            }
                        )
                        .size(200.dp)
                )
            }
            //Espace entre l'image et le texte
            Spacer(Modifier.height(20.dp))
            //Text indiquant l'action à mener
            Text(
                stringResource(R.string.description_third_floor),
                fontSize = 16.sp
            )




        }
    }
}
//Prévisualisation de l'interface
@Preview
@Composable
fun ThirdScreenPreview(){
//    ThirdScreen()
}

