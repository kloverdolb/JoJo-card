package com.example.task3

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Badge
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.task3.ui.theme.DarkPurple
import com.example.task3.ui.theme.Task3Theme
import com.example.task3.ui.theme.Yellow
import java.nio.file.WatchEvent
import kotlin.collections.listOf

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Task3Theme() {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ){
                    standName()
                    personname()
                    avatar()
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun personname() {
    Column(
        modifier = Modifier
            .padding(top = 60.dp, start = 200.dp, end = 15.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        horizontalAlignment = Alignment.End
    ) {

        val decr = """
            Джотаро Куджо — высокий и атлетичный юноша с пронзительным взглядом и вечно нахмуренными бровями. Его фирменный образ дополняет чёрная школьная форма гакуран с золотой цепью на воротнике и кепка, козырёк которой плавно переходит в тёмные волосы. За внешней холодностью, молчаливостью и грубоватыми манерами скрывается человек с обострённым чувством справедливости и готовностью защищать близких любой ценой. Он обладает поразительным самообладанием, позволяющим ему сохранять ясный ум и блефовать даже в самых смертоносных ситуациях. В бою Джотаро полагается на свой невероятно сильный и быстрый стенд Star Platinum, способный останавливать время.
        """.trimIndent()
        var PersonName by remember { mutableStateOf("Джотаро Куджо") }
        var Badge by remember { mutableStateOf("JoJo's Bizarre Adventure") }
        var Desc by remember { mutableStateOf("$decr") }
        // Поле для ввода текста
        // Поле с обводкой
        TextField(
            label = {Text(
                text = "ИМЯ ПЕРСОНАЖА",
                color = DarkPurple,
                fontSize = 10.sp
            )},
            colors = TextFieldDefaults.colors(
                focusedTextColor = DarkPurple,
                unfocusedTextColor = DarkPurple,
                focusedContainerColor = Yellow,
                unfocusedContainerColor = Yellow
            ),
            textStyle = TextStyle(
                fontFamily = FontFamily.Serif,
                fontSize = 15.sp
            ),
            modifier = Modifier
                .height(50.dp)
                .width(190.dp),
            value = PersonName,
            onValueChange = { PersonName = it },
            shape = RoundedCornerShape(10.dp))
        TextField(
            label = {Text(
                text = "НАЗВАНИЕ АНИМЕ",
                color = DarkPurple,
                fontSize = 10.sp
            )},
            colors = TextFieldDefaults.colors(
                focusedTextColor = DarkPurple,
                unfocusedTextColor = DarkPurple,
                focusedContainerColor = Yellow,
                unfocusedContainerColor = Yellow
            ),
            textStyle = TextStyle(
                fontFamily = FontFamily.Serif,
                fontSize = 15.sp
            ),
            modifier = Modifier
                .width(190.dp),
            value = Badge,
            onValueChange = { Badge = it },
            singleLine = false,
            maxLines = 2,
            shape = RoundedCornerShape(10.dp))
        TextField(
            label = {Text(
                text = "ОПИСАНИЕ",
                color = DarkPurple,
                fontSize = 10.sp
            )},
            colors = TextFieldDefaults.colors(
                focusedTextColor = DarkPurple,
                unfocusedTextColor = DarkPurple,
                focusedContainerColor = Yellow,
                unfocusedContainerColor = Yellow
            ),
            textStyle = TextStyle(
                fontFamily = FontFamily.Serif,
                fontSize = 15.sp
            ),
            modifier = Modifier
                .width(190.dp),
            value = Desc,
            onValueChange = { Desc = it },
            singleLine = false,
            maxLines = 5,
            shape = RoundedCornerShape(10.dp))

    }
}
//создание функции - выбора фото для стенда и авы персонажа
@Composable
fun PhotoSelect(
    photolist: List<Int>,
    p1: Int,
    p2: Int,
    p3: Int,
    imagesize: Int,
    isMustBadge: Boolean,
    bordercolor: Color,
    textForBadge: String) {
    var selected by remember { mutableIntStateOf(photolist[0]) }
    var selector by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .padding(top = p1.dp, start = p2.dp, end = p3.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Box(
            contentAlignment = Alignment.TopStart
        ) {
            Image(
                painter = painterResource(id = selected),
                contentDescription = "Текущий аватар",
                modifier = Modifier
                    .size(imagesize.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .border(6.dp, color=bordercolor, shape=RoundedCornerShape(16.dp))
                    .clickable { selector = !selector }
            )
            if (isMustBadge == true){
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .padding(12.dp)
                        .width(40.dp)
                        .height(20.dp)
                        .background(
                            color = MaterialTheme.colorScheme.secondary,
                            shape = RoundedCornerShape(10.dp)
                        )
                ) {
                    Text(
                        text = textForBadge,
                        color = DarkPurple,
                        fontSize = 12.sp
                    )
                }

            }
        }
        AnimatedVisibility(visible = selector) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .background(
                        color = Color.Transparent,
                        shape = RoundedCornerShape(10.dp)
                    )

            ) {
                for (av in photolist) {
                    val isselected = av == selected
                    Image(
                        painter = painterResource(id = av),
                        contentDescription = "Смена аватара",
                        modifier = Modifier
                            .size(75.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .border(
                                if (isselected) 6.dp else 4.dp,
                                if (isselected) Color.Green else Color.White
                            )
                            .clickable {
                                selected = av
                                selector = false
                            }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun avatar(){
    PhotoSelect(
        listOf(
            R.drawable.photo_2026_01_30_13_38_40,
            R.drawable.photo_2026_09_01_08_32_54,
            R.drawable.photo_2026_09_20_23_33_47
        ),
        60,
        16,
        100,
        180,
        true,
        MaterialTheme.colorScheme.secondary,
        "S++"
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun standName(){
    Box{
        Box(
            modifier = Modifier
                .padding(top = 254.dp, start = 16.dp)
                .height(236.dp)
                .width(180.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Yellow),
            contentAlignment = Alignment.TopCenter
        ) {
            var stand by remember { mutableStateOf("Star Platinum") }
            TextField(
                label = {
                    Text(
                        text = "ИМЯ СТЕНДА",
                        color = DarkPurple,
                        fontSize = 10.sp
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedTextColor = DarkPurple,
                    unfocusedTextColor = DarkPurple,
                    focusedContainerColor = Yellow,
                    unfocusedContainerColor = Yellow
                ),
                textStyle = TextStyle(
                    fontFamily = FontFamily.Serif,
                    fontSize = 15.sp
                ),
                modifier = Modifier
                    .padding(top=5.dp)
                    .height(50.dp)
                    .width(170.dp)
                    .border(width = 3.dp, color=DarkPurple, shape = RoundedCornerShape(10.dp)),
                value = stand,
                onValueChange = { stand = it },
                shape = RoundedCornerShape(10.dp)
            )
        }
        PhotoSelect(
            listOf(
                R.drawable.stand1,
                R.drawable.starplatinuminfobox,
                R.drawable.i6jmk2t4e4e51
            ),
            314,
            21,
            0,
            170,
            false,
            DarkPurple,
            ""
        )
    }
}