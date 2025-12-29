package com.example.jettrivia.screens

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.jettrivia.component.Questions

@Composable
fun TriviaHome(modifier: Modifier = Modifier,viewModel: QuestionsViewModel = hiltViewModel()) {
    Questions(modifier,viewModel)
}

