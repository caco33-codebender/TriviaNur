package com.caco.trivianur.ui.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.ParagraphStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.caco.trivianur.ui.theme.Color1Blue
import com.caco.trivianur.ui.theme.FontumBarla012souvenirdemibt

@Composable
fun ScoreBar(
    correctAnswerCount: Int,
    wrongAnswerCount: Int,
) {
    val correctScore = remember(correctAnswerCount){correctAnswerCount}
    val wrongScore = remember(wrongAnswerCount) {wrongAnswerCount}

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .border(
                width = 2.dp,
                color = Color.White,
                shape = RoundedCornerShape(34.dp)
            )
            .clip(RoundedCornerShape(50)),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(0.5f)
                    .background(Color.Green)
                    .padding(10.dp),
                contentAlignment = Alignment.CenterEnd
            ) {
                Text("$correctScore",
                    style = TextStyle(
                        fontSize = 18.sp,
                        fontFamily = FontumBarla012souvenirdemibt,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    ))
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(0.5f)
                    .background(Color.Red)
                    .padding(10.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Text("$wrongScore",
                    style = TextStyle(
                        fontSize = 18.sp,
                        fontFamily = FontumBarla012souvenirdemibt,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    ))
            }
        }
    }
}

@Preview
@Composable
private fun ScoreBarPreview() {
    ScoreBar(
        correctAnswerCount = 10,
        wrongAnswerCount = 20
    )
}

@Composable
fun QuestionTrackerBar(
    counter : Int,  //Kaçıncı soruda olduğunu belirtir..
    outOf : Int     // kaç soru olduğunu belirtir..
) {
    Text(
        text = buildAnnotatedString {
            withStyle(style = ParagraphStyle(textIndent = TextIndent.None)){
                withStyle(style = SpanStyle(
                    color = Color.Black,
                    fontFamily = FontumBarla012souvenirdemibt,
                    fontWeight = FontWeight.Bold,
                    fontSize = 30.sp
                )){
                    append("Soru ${counter + 1} / ")
                    withStyle(
                        style = SpanStyle(
                            color = Color.Black,
                            fontFamily = FontumBarla012souvenirdemibt,
                            fontWeight = FontWeight.Light,
                            fontSize = 17.sp
                        )
                    ){
                        append("$outOf")
                    }
                }
            }
        }
    )
}


@Preview
@Composable
private fun QuestionTrackerBarPreview() {
    QuestionTrackerBar(
        counter = 10,
        outOf = 100
    )
}

@Preview
@Composable
fun DrawDottedLine() {
    val pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(5.dp)
            .padding(vertical = 5.dp)
    ){
        drawLine(
            color = Color(0xFF543E0B),
            start = Offset(0f,0f),
            end = Offset(size.width,0f),
            pathEffect = pathEffect,
            strokeWidth = 5f
        )
    }
}

@Composable
fun QuestionChoicesLayout(
    questionChoicesState: MutableList<String>,
    userAnswerState : MutableState<Int?>,
    answerAction: (Int) -> Unit,
    isNextButtonPassive: MutableState<Boolean>,
    correctAnswerState : MutableState<Boolean?>
) {
    questionChoicesState.forEachIndexed { index, s ->
        Row(
            modifier = Modifier
                .padding(vertical = 5.dp, horizontal = 10.dp)
                .fillMaxWidth()
                .wrapContentHeight()
                .defaultMinSize(minHeight = 45.dp)
                .border(
                    2.dp,
                    color = Color1Blue,
                    shape = RoundedCornerShape(15.dp)
                )
                .clip(RoundedCornerShape(50))
                .background(Color.Transparent),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start

        ) {
            RadioButton(
                selected = (userAnswerState.value == index),
                onClick = {
                    answerAction.invoke(index)
                    isNextButtonPassive.value = true
                },
                enabled = !isNextButtonPassive.value,
                modifier = Modifier.padding(start = 15.dp),
                colors = RadioButtonDefaults.colors(
                    disabledSelectedColor = if (correctAnswerState.value == true && index == userAnswerState.value){
                        Color(0xFF006400)
                    }else{
                        Color.Red
                    },
                    disabledUnselectedColor = Color1Blue,
                    unselectedColor = Color.Black
                )
            )

            val annotatedString = buildAnnotatedString {
                withStyle(
                    style = SpanStyle(
                        fontWeight = FontWeight.Medium,
                        fontFamily = FontumBarla012souvenirdemibt,
                        color =  if (correctAnswerState.value == true && index == userAnswerState.value){
                            Color(0xFF006400)
                        }else if (correctAnswerState.value == false && index == userAnswerState.value) {
                            Color.Red

                        } else {
                            Color.Black
                        },
                        fontSize = 15.sp
                    )
                ){
                    append(s)
                }
            }
            Text(annotatedString)

        }
    }
}

@Preview
@Composable
private fun QuestionChoicesLayoutPreview() {
    QuestionChoicesLayout(
        questionChoicesState = mutableListOf("A","B","C","D"),
        userAnswerState = remember { mutableStateOf(null) },
        answerAction = {},
        isNextButtonPassive = remember {mutableStateOf(false)},
        correctAnswerState = remember { mutableStateOf(false) }
    )
}
