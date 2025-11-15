package com.example.lemonade

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MyTopAppBar(){
    //création du AppBar
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Yellow)
            .height(80.dp),
        contentAlignment = Alignment.Center
    ){
        Text(
            stringResource(R.string.app_name),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold

        )
    }
}

@Preview
@Composable
fun MyTopAppBarPreview(){
//    MyTopAppBar()
}