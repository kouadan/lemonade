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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
fun SecondScreen(navigation: NavController = rememberNavController()){
    //création des variables pour la vérification du nombre de clics
    var cliknumberrequired by remember{ mutableIntStateOf((2 .. 4).random()) }
    var cliknumber by remember{ mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            //importation de la fonction contenant le AppBar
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
                    painter = painterResource(R.drawable.lemon_squeeze),
                    contentDescription = stringResource(R.string.description_second_floor),
                    modifier = Modifier
                        .clickable(
                            true,
                            onClick = {
                                //vérifivation du nombre de clics
                                cliknumber++

                                if (cliknumber == cliknumberrequired){
                                    //navigation vers la troisième étape
                                    navigation.navigate("thirdStep")
                                }
                            }
                        )
                        .size(200.dp)
                )
            }
            //Espace entre le bouton image et le texte
            Spacer(Modifier.height(20.dp))
            //Texte indiquant l'action à mener
            Text(
                stringResource(R.string.description_second_floor),
                fontSize = 16.sp
            )




        }
    }
}
//Prévisualisation de l'interface
@Preview
@Composable
fun SecondScreenPreview(){
//    SecondScreen()
}

