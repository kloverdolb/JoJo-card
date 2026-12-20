package com.example.task3

import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Badge
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import com.example.task3.containerForAbilities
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
                val focusManager2 = LocalFocusManager.current
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(Unit){
                            detectTapGestures(onTap = {
                                focusManager2.clearFocus()
                            })
                        },
                    color = MaterialTheme.colorScheme.background
                ){
                    Box(modifier=Modifier.fillMaxSize()) {
                        standName()
                        personname()
                        avatar()
                        abilities()
                    }
                }
            }
        }
    }
}
@Composable
fun personname() {
    Column(
        modifier = Modifier
            .padding(top = 60.dp, start = 215.dp, end = 15.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        horizontalAlignment = Alignment.End
    ) {

        val decr = """
            Джотаро Куджо — высокий и атлетичный юноша с пронзительным взглядом и вечно нахмуренными бровями. Его фирменный образ дополняет чёрная школьная форма гакуран с золотой цепью на воротнике и кепка, козырёк которой плавно переходит в тёмные волосы. За внешней холодностью, молчаливостью и грубоватыми манерами скрывается человек с обострённым чувством справедливости и готовностью защищать близких любой ценой. Он обладает поразительным самообладанием, позволяющим ему сохранять ясный ум и блефовать даже в самых смертоносных ситуациях. В бою Джотаро полагается на свой невероятно сильный и быстрый стенд Star Platinum, способный останавливать время.
        """.trimIndent()
        val st = "Star Platinum - гума- ноидный стенд ближнего боя. Обла- дает невероятной силой и скоростью ударов."
        var PersonName by remember { mutableStateOf("Джотаро Куджо") }
        var Badge by remember { mutableStateOf("JoJo's Bizarre Adventure") }
        var Desc by remember { mutableStateOf("$decr") }
        var standdesc by remember {mutableStateOf(st)}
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
                .wrapContentWidth(),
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
                .wrapContentWidth(),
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
                .wrapContentWidth(),
            value = Desc,
            onValueChange = { Desc = it },
            singleLine = false,
            maxLines = 4,
            shape = RoundedCornerShape(10.dp))
        TextField(
            label = {Text(
                text = "ОПИСАНИЕ СТЕНДА",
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
                .wrapContentWidth(),
            value = standdesc,
            onValueChange = { standdesc = it },
            singleLine = false,
            maxLines = 6,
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
                    .clip(RoundedCornerShape(10.dp))
                    .border(6.dp, color=bordercolor, shape=RoundedCornerShape(10.dp))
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
        Yellow,
        "S++"
    )
}

@Composable
fun standName(){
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
//функция для обработки гифок для способностей
@Composable
fun GifImage(modifier: Modifier = Modifier, gifvalue: Int) {
    val context = LocalContext.current
    val imageLoader = remember {
        ImageLoader.Builder(context)
            .components {
                add(ImageDecoderDecoder.Factory())
            }
            .build()
    }
    AsyncImage(
        model = gifvalue,
        imageLoader = imageLoader,
        contentDescription = null,
        modifier = modifier.size(120.dp),
        contentScale = ContentScale.Crop

    )
}
@Composable
fun containerForAbilities(gifvalue: Int, ability: String, abilityChange: (String) -> Unit, abilitydesc: String, abilitydescchange: (String) -> Unit, fntsize: Int) {
    Column(
        verticalArrangement = Arrangement.spacedBy(6.dp),
        horizontalAlignment = Alignment.End
    ) {
        Box(
            modifier = Modifier
                .padding(top = 0.dp, end = 16.dp)
                .height(150.dp)
                .width(250.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Yellow),
            contentAlignment = Alignment.TopEnd
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(1.dp),
                horizontalAlignment = Alignment.End
            ) {
                BasicTextField(
                    value = ability,
                    onValueChange = abilityChange,
                    textStyle = TextStyle(
                        textAlign = TextAlign.Center,
                        fontFamily = FontFamily.Serif,
                        fontSize = fntsize.sp
                    ),
                    modifier = Modifier
                        .padding(5.dp)
                        .height(30.dp)
                        .width(140.dp)
                        .background(
                            color = Yellow,
                            shape = RoundedCornerShape(10.dp)
                        )
                        .border(
                            2.dp, color = DarkPurple, shape = RoundedCornerShape(5.dp)
                        ),
                    decorationBox = { innerTextField ->
                        Box(
                            modifier = Modifier
                                .padding(horizontal = 6.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            if (ability.isEmpty()) {
                                Text(
                                    "...",
                                    color = Color.Gray,
                                    fontSize = 14.sp
                                )
                            }
                            innerTextField()
                        }
                    }

                )
                BasicTextField(
                    value = abilitydesc,
                    onValueChange = abilitydescchange,
                    textStyle = TextStyle(
                        textAlign = TextAlign.Start,
                        fontFamily = FontFamily.Serif,
                        fontSize = 11.sp
                    ),
                    modifier = Modifier
                        .padding(end=5.dp)
                        .heightIn(min=30.dp, max=103.dp)
                        .width(140.dp)
                        .background(
                            color = Yellow,
                            shape = RoundedCornerShape(10.dp)
                        )
                        .border(
                            2.dp, color = DarkPurple, shape = RoundedCornerShape(5.dp)
                        ),
                    decorationBox = { innerTextField ->
                        Box(
                            modifier = Modifier
                                .padding(5.dp),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            if (abilitydesc.isEmpty()) {
                                Text(
                                    "...",
                                    color = Color.Gray,
                                    fontSize = 14.sp
                                )
                            }
                            innerTextField()
                        }
                    }

                )
            }
            GifImage(
                modifier = Modifier
                    .padding(top=15.dp, end=153.dp, start=5.dp)
                    .width(90.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .border(width=2.dp, color=DarkPurple, RoundedCornerShape(10.dp)),
                gifvalue
            )
        }
    }
}
@Composable
fun abilities(){
    var ability1 by remember { mutableStateOf("ORA-ORA-ORA!") }
    var descr1 by remember {mutableStateOf("Star Platinum наносит сокрушительные уда- ры со скоростью, пре- вышающей скорость света. Во время удара стенд издает боевой клич «Ора!».")}
    var ability2 by remember {mutableStateOf("Star Finger")}
    var descr2 by remember {mutableStateOf("Вытягивает средний и указательный пальцы с огромной скоростью на пару метров, благо- даря чему можно со- вершить внезапную атаку на дистанции.")}
    var ability3 by remember {mutableStateOf("Star Platinum: The World!")}
    var descr3 by remember {mutableStateOf("Способность останав- ливает время до 5 се- кунд. Джотаро исполь- зует ее лишь в край- них ситуациях из-за того, что The World требует много сил.")}

    val abilitieslist = listOf(
        R.drawable.doc_2026_12_20_16_37_39,
        R.drawable.doc_2026_12_20_16_37_37,
        R.drawable.doc_2026_12_20_16_37_31,
        R.drawable.doc_2026_12_20_21_51_06
    )
    var abilitiess = remember {mutableStateListOf(
        mutableListOf(abilitieslist[0], ability1,  descr1, 14),
        mutableListOf(abilitieslist[1], ability2,  descr2, 14),
        mutableListOf(abilitieslist[2], ability3,  descr3, 12)
    )}
    var selectorforabilities by remember {mutableStateOf(false)}
    Button(
        modifier = Modifier
            .padding(top = 440.dp, end=10.dp, start=217.dp)
            .wrapContentWidth()
            .wrapContentHeight()
        ,
        shape = (RoundedCornerShape(10.dp)),
        onClick = {
            selectorforabilities = !selectorforabilities
        },
        colors = ButtonDefaults.buttonColors(containerColor = Yellow)
    ){
        Text("СПОСОБНОСТИ СТЕНДА", color = DarkPurple, fontSize = 12.sp, maxLines = 1)
    }
    AnimatedVisibility(
        visible = selectorforabilities,
        enter = slideInVertically(initialOffsetY = {-it}) + fadeIn(),
        exit = slideOutVertically(targetOffsetY = {-it}) + fadeOut() ) {
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 500.dp, start = 155.dp)
        ) {
            items(abilitiess) { av ->
                containerForAbilities(
                    av[0] as Int,
                    av[1] as String,
                    { av[1] = it },
                    av[2] as String,
                    { av[2] = it },
                    av[3] as Int
                )
            }
            item() {
                Button(
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Yellow
                    ),
                    modifier = Modifier
                        .padding(end = 5.dp)
                        .width(250.dp)
                        .border(
                            2.dp, color = DarkPurple, shape = RoundedCornerShape(5.dp)
                        ),
                    onClick = {
                        abilitiess.add(
                            mutableStateListOf(
                                abilitieslist[3], "", "", 14
                            )
                        )
                    }
                ) {
                    Text("Добавить способность", color = DarkPurple)
                }
            }
        }
    }

}

//превью функций - отдельно, потому что box в самом верхнем корне перекрывает
//бэкграунд для того, чтобы фоны элементов не расплывались
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun standNamePreview(){
    Task3Theme{
        Box(){
            standName()
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun personnamePreview(){
    Task3Theme{
        Box(){
            personname()
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun avatarPreview(){
    Task3Theme{
        Box(){
            avatar()
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun containerPreview(){
    Task3Theme{
        Box(){
            abilities()
        }
    }
}
