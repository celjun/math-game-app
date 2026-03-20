package com.example.mathgame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MathGameApp()
        }
    }
}

@Composable
fun MathGameApp() {

    var screen by remember { mutableStateOf("start") }
    var totalQuestions by remember { mutableStateOf(0) }
    var currentQuestion by remember { mutableStateOf(1) }
    var correct by remember { mutableStateOf(0) }
    var wrong by remember { mutableStateOf(0) }

    var num1 by remember { mutableStateOf(0) }
    var num2 by remember { mutableStateOf(0) }

    var userAnswer by remember { mutableStateOf("") }

    // Function to generate new question
    fun generateQuestion() {
        num1 = Random.nextInt(1, 10)
        num2 = Random.nextInt(1, 10)
    }

    when (screen) {

        // START SCREEN
        "start" -> {
            var input by remember { mutableStateOf("") }

            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text("Math Game", fontSize = 30.sp)

                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    label = { Text("Number of Questions") }
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(onClick = {
                    totalQuestions = input.toIntOrNull() ?: 0
                    if (totalQuestions > 0) {
                        correct = 0
                        wrong = 0
                        currentQuestion = 1
                        generateQuestion()
                        screen = "question"
                    }
                }) {
                    Text("Start")
                }
            }
        }

        // QUESTION SCREEN
        "question" -> {

            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {


                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Correct: $correct")
                    Text("Wrong: $wrong")
                }

                Spacer(modifier = Modifier.height(40.dp))

                Text(
                    "$num1 + $num2 = ?",
                    fontSize = 32.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(
                    value = userAnswer,
                    onValueChange = { userAnswer = it },
                    label = { Text("Your Answer") }
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(onClick = {

                    val answer = userAnswer.toIntOrNull()

                    if (answer == num1 + num2) {
                        correct++
                    } else {
                        wrong++
                    }

                    userAnswer = ""

                    if (currentQuestion < totalQuestions) {
                        currentQuestion++
                        generateQuestion()
                    } else {
                        screen = "result"
                    }

                }) {
                    Text("Next")
                }

                Spacer(modifier = Modifier.height(10.dp))

                Button(onClick = {
                    screen = "start"
                }) {
                    Text("Cancel")
                }
            }
        }

        // RESULT SCREEN
        "result" -> {

            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text("Result", fontSize = 30.sp)

                Spacer(modifier = Modifier.height(20.dp))

                Text("Correct: $correct")
                Text("Wrong: $wrong")

                Spacer(modifier = Modifier.height(20.dp))

                Button(onClick = {
                    screen = "start"
                }) {
                    Text("Play Again")
                }
            }
        }
    }
}