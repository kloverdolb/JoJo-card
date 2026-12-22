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
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Badge
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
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
import com.example.task3.ui.theme.interFont
import com.example.task3.ui.theme.mainfont
import com.example.task3.ui.theme.montserratFont
import java.nio.file.WatchEvent
import kotlin.collections.listOf
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Task3Theme() {
                //инициализация фокус менеджера для того, чтобы убирать курсор при тапе вне элемента
                val focusManager2 = LocalFocusManager.current
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(color=DarkPurple)
                        .navigationBarsPadding()
                        .statusBarsPadding()
                        .pointerInput(Unit){
                            detectTapGestures(onTap = {
                                focusManager2.clearFocus()
                            })
                        },
                    color = DarkPurple
                ){
                    Box(modifier=Modifier.fillMaxSize()) {
                        personname()
                        Notes("ewfvqaq")
                        statsforstand()
                        abilities()
                        standName()
                        avatar()
                    }
                }
            }
        }
    }
}
@Composable
fun infoblock(stext: String, st: String, stOnValue: (String) -> Unit, mxlines: Int){
    Box(
        modifier = Modifier
            .wrapContentWidth()
            .wrapContentHeight()
            .clip(RoundedCornerShape(10.dp))
            .background(Yellow),
        contentAlignment = Alignment.TopStart
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                modifier = Modifier
                    .padding(start=8.dp, top = 8.dp, end = 8.dp),
                text = stext,
                color = DarkPurple,
                fontSize = 11.sp,
                fontFamily = montserratFont,
                style = TextStyle(
                    lineHeight = 10.sp,
                    platformStyle = PlatformTextStyle(includeFontPadding = false)
                )
            )
            BasicTextField(
                value = st,
                onValueChange = stOnValue,
                maxLines = mxlines,
                textStyle = TextStyle(
                    fontFamily = interFont,
                    fontSize = 14.sp,
                ),
                modifier = Modifier
                    .wrapContentHeight()
                    .width(200.dp),

                decorationBox = { innerText ->
                    Box(
                        modifier = Modifier
                            .padding(start=8.dp, bottom=8.dp, end=8.dp)
                    ) {
                        innerText()
                    }
                }
            )
        }
    }
}
@Composable
@Preview(showBackground = true, showSystemUi = true)
fun personname() {
    Column(
        modifier = Modifier
            .padding(top = 15.dp, start = 215.dp, end = 15.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        horizontalAlignment = Alignment.End
    ) {

        val decr = "Джотаро Куджо - главный персонаж манги и аниме «JoJo's Bizarre Adventure: Stardust Crusaders», а также один из ключевых персонажей в 4 и 6 частях. В этих трёх частях он проходит путь от эгоистичного угрюмого подростка до отца, который готов защитить свою дочь ценой всей Вселенной. Он способен сохранять здравый ум и блефовать даже в самых смертоносных ситуациях. Обладает стендом - некой духовной энергией в физической форме."
        val st = "Star Platinum - гума- ноидный стенд ближ- него боя. Обладает невероятной силой и скоростью ударов."
        var PersonName by remember { mutableStateOf("Джотаро Куджо") }
        var Badge by remember { mutableStateOf("JoJo's Bizarre Adventure") }
        var Desc by remember { mutableStateOf("$decr") }
        var standdesc by remember {mutableStateOf(st)}
        // Поле для ввода текста
        // Поле с обводкой
        infoblock("ИМЯ ПЕРСОНАЖА", PersonName, {PersonName = it}, 1)
        infoblock("НАЗВАНИЕ АНИМЕ", Badge, {Badge = it}, 2)
        infoblock("ОПИСАНИЕ ПЕРСОНАЖА", Desc, {Desc = it}, 6)
        infoblock("ОПИСАНИЕ СТЕНДА", standdesc, {standdesc=it}, 5)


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
    textsForBadge: List<String>?) {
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
                var textforBadge by remember {mutableStateOf(textsForBadge?.get(0) ?: "null")}
                textforBadge = when(selected){
                    photolist[0] -> textsForBadge?.get(0) ?: "null"
                    photolist[1] -> textsForBadge?.get(1) ?: "null"
                    photolist[2] -> textsForBadge?.get(2) ?: "null"
                    else -> "S+"
                }
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .padding(12.dp)
                        .wrapContentWidth()
                        .wrapContentHeight()
                        .background(
                            color = MaterialTheme.colorScheme.secondary,
                            shape = RoundedCornerShape(3.dp)
                        )
                ) {
                    Text(
                        text = textforBadge,
                        fontFamily = montserratFont,
                        color = DarkPurple,
                        fontSize = 12.sp,
                        modifier = Modifier
                            .border(width = 1.dp, color=DarkPurple,shape= RoundedCornerShape(3.dp))
                            .padding(start=3.dp, end=3.dp)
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
        15,
        15,
        100,
        180,
        true,
        Yellow,
        listOf("1988 г.", "1999 г.", "2012 г.")
    )
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun standName(){
    Box(
        modifier = Modifier
            .padding(top = 209.dp, start = 15.dp)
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
                    fontSize = 10.sp,
                    fontFamily = montserratFont
                )
            },
            colors = TextFieldDefaults.colors(
                focusedTextColor = DarkPurple,
                unfocusedTextColor = DarkPurple,
                focusedContainerColor = Yellow,
                unfocusedContainerColor = Yellow
            ),
            textStyle = TextStyle(
                fontFamily = interFont,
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
        269,
        20,
        0,
        170,
        false,
        DarkPurple,
        null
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
                .border(width = 3.dp, color=DarkPurple, shape = RoundedCornerShape(10.dp))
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
                        fontFamily = montserratFont,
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
                                    "Название способности...",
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
                        fontFamily = interFont,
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
@Preview(showBackground = true, showSystemUi = true)
fun abilities(){
    var ability1 by remember { mutableStateOf("ORA-ORA-ORA!") }
    var descr1 by remember {mutableStateOf("Star Platinum наносит сокрушительные уда- ры со скоростью, пре- вышающей скорость света. Во время удара стенд издает боевой клич «Ора!».")}
    var ability2 by remember {mutableStateOf("Star Finger")}
    var descr2 by remember {mutableStateOf("Вытягивает средний и указательный пальцы с огромной скоростью на пару метров, благо- даря чему можно со- вершить внезапную атаку на дистанции.")}
    var ability3 by remember {mutableStateOf("Star Platinum: The World!")}
    var descr3 by remember {mutableStateOf("Способность останав- ливает время до 5 се- кунд. Джотаро исполь- зует ее лишь в край- них ситуациях из-за того, что The World требует много сил.")}
    var ability4 by remember {mutableStateOf("The Vadim is coming")}
    var descr4 by remember {mutableStateOf("Призывает сильней- шего персонажа во вселенной - Вадима, обладающим стендом Wonder of You Requiem Overheaven: Go Beyound: Bite the Dust")}

    val abilitieslist = listOf(
        R.drawable.doc_2026_12_20_16_37_39,
        R.drawable.doc_2026_12_20_16_37_37,
        R.drawable.doc_2026_12_20_16_37_31,
        R.drawable.doc_2026_12_20_21_51_06,
        R.drawable.doc_2026_12_22_14_58_27
    )
    var abilitiess = remember {mutableStateListOf(
        mutableListOf(abilitieslist[0], ability1,  descr1, 14),
        mutableListOf(abilitieslist[1], ability2,  descr2, 14),
        mutableListOf(abilitieslist[2], ability3,  descr3, 12),
        mutableListOf(abilitieslist[4], ability4,  descr4, 12),
    )}
    var selectorforabilities by remember {mutableStateOf(false)}
    var textfor by remember {mutableStateOf(Icons.Default.KeyboardArrowDown)}
    Button(
        modifier = Modifier
            .padding(top = 401.dp, end=15.dp, start=214.dp)
            .width(200.dp)
            .wrapContentHeight()
        ,
        shape = (RoundedCornerShape(10.dp)),
        onClick = {
            selectorforabilities = !selectorforabilities
            if (selectorforabilities == false) {
                textfor = Icons.Default.KeyboardArrowDown
            }else{
                textfor = Icons.Default.KeyboardArrowUp
            }
        },
        colors = ButtonDefaults.buttonColors(containerColor = Yellow)
    ){
        Text(text="СПОСОБНОСТИ", color = DarkPurple, fontFamily = montserratFont,fontSize = 12.sp, maxLines = 1)
        Icon(
            imageVector = textfor,
            contentDescription = null,
            modifier = Modifier
                .padding(start=5.dp)
                .size(20.dp),
            tint = DarkPurple
        )
    }
    AnimatedVisibility(
        visible = selectorforabilities,
        enter = slideInVertically(initialOffsetY = {-it}) + fadeIn(),
        exit = slideOutVertically(targetOffsetY = {-it}) + fadeOut() ) {
        LazyColumn(
            contentPadding = PaddingValues(bottom = 200.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 460.dp, start = 155.dp)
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
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(2.dp, color = DarkPurple),
                    modifier = Modifier
                        .padding(end = 5.dp)
                        .width(250.dp),
                    onClick = {
                        abilitiess.add(
                            mutableStateListOf(
                                abilitieslist[3], "", "", 14
                            )
                        )
                    }
                ) {
                    Text("Добавить способность", color = DarkPurple, fontFamily = montserratFont)
                }
            }
        }
    }

}

//создание графика показателей стенда
@Composable
fun graphForStand(vals: List<Float>, modifier: Modifier = Modifier, linecolor: Color){
    val textMeasurer = rememberTextMeasurer()
    Canvas(modifier=modifier) {
        translate(left = 20f, top = 10f) {
            //задание координат основных переменных
            val center = Offset((size.width - 20.dp.toPx()) / 2f, (size.height - 20.dp.toPx()) / 2f)
            val maxRad = ((size.minDimension - 20.dp.toPx()) / 2f) * 0.9f
            val anglestep = (2.0 * PI) / 6 //т.к. всего 6 показателей
            val startAngle = PI / 2
            val points = mutableListOf<Offset>()
            val pointsE = mutableListOf<Offset>()
            val pointsD = mutableListOf<Offset>()
            val pointsC = mutableListOf<Offset>()
            val pointsB = mutableListOf<Offset>()
            val pointsA = mutableListOf<Offset>()
            for (id in 0..5) {
                val clamped = vals[id].coerceIn(0.2f, 1f)
                val clampedE = 0.2f
                val clampedD = 0.4f
                val clampedC = 0.6f
                val clampedB = 0.8f
                val clampedA = 1f
                val angle = startAngle + id * anglestep
                val rad = maxRad * clamped
                val radE = maxRad * clampedE
                val radD = maxRad * clampedD
                val radC = maxRad * clampedC
                val radB = maxRad * clampedB
                val radA = maxRad * clampedA

                points.add(
                    Offset(
                        x = center.x + (rad * cos(angle)).toFloat(),
                        y = center.y + (rad * sin(angle)).toFloat()
                    )
                )
                pointsE.add(
                    Offset(
                        x = center.x + (radE * cos(angle)).toFloat(),
                        y = center.y + (radE * sin(angle)).toFloat()
                    )
                )
                pointsD.add(
                    Offset(
                        x = center.x + (radD * cos(angle)).toFloat(),
                        y = center.y + (radD * sin(angle)).toFloat()
                    )
                )
                pointsC.add(
                    Offset(
                        x = center.x + (radC * cos(angle)).toFloat(),
                        y = center.y + (radC * sin(angle)).toFloat()
                    )
                )
                pointsB.add(
                    Offset(
                        x = center.x + (radB * cos(angle)).toFloat(),
                        y = center.y + (radB * sin(angle)).toFloat()
                    )
                )
                pointsA.add(
                    Offset(
                        x = center.x + (radA * cos(angle)).toFloat(),
                        y = center.y + (radA * sin(angle)).toFloat()
                    )
                )
            }
            val pointsForStats = mutableListOf(pointsE, pointsD, pointsC, pointsB, pointsA)
            val polygonPathForPoints = Path().apply {
                for (pointsS in pointsForStats) {
                    for (id in points.indices) {
                        val point = points[id]
                        if (id == 0) {
                            moveTo(point.x, point.y)
                        } else {
                            lineTo(point.x, point.y)
                        }
                    }
                    lineTo(points[0].x, points[0].y)
                }
            }

            val polygonPath = Path().apply {
                for (id in points.indices) {
                    val point = points[id]
                    if (id == 0) {
                        moveTo(point.x, point.y)
                    } else {
                        lineTo(point.x, point.y)
                    }
                }
                lineTo(points[0].x, points[0].y)
            }
            drawPath(
                path = polygonPath,
                color = Color(0xFF9AD4F5)
            )
            for (point in points) {
                drawLine(
                    color = Color(0xFFDA70D6),
                    start = center,
                    end = point,
                    strokeWidth = 2.dp.toPx()
                )
            }
            for (id in 0..5) {
                val point = points[id]
                val nextPoint = points[(id + 1) % points.size]
                drawLine(
                    color = Color(0xFFDA70D6),
                    start = point,
                    end = nextPoint,
                    strokeWidth = 3.dp.toPx()
                )
            }
            val stat = listOf("DUR", "PRE", "DEV", "PWR", "SPD", "RNG")
            for (pointss in pointsForStats) {
                for (id in 0..5) {
                    val point = pointss[id]
                    val nextPoint = pointss[(id + 1) % pointss.size]
                    drawLine(
                        color = Color(0xFFDA70D6),
                        start = point,
                        end = nextPoint,
                        strokeWidth = 3.dp.toPx()
                    )
                }
            }
            var count = 0
            for (p in pointsForStats[4]) {
                val par1 = when (count) {
                    1 -> -5f
                    2 -> -35f
                    3 -> -45f
                    4 -> -35f
                    5 -> -5f
                    else -> 0f
                }
                val par2 = when (count) {
                    1 -> -40f
                    2 -> -40f
                    4 -> -20f
                    5 -> -20f
                    else -> -30f
                }
                val word = textMeasurer.measure(
                    text = stat[count],
                    style = TextStyle(fontSize = 11.sp, color = Color.Black)
                )
                drawText(
                    textLayoutResult = word,
                    topLeft = Offset(p.x + par2, p.y + par1)
                )
                count += 1
            }
            val rank = listOf("E", "D", "C", "B", "A")
            var i = 0
            for (p in pointsForStats) {
                val letter = textMeasurer.measure(
                    text = rank[i],
                    style = TextStyle(fontSize = 12.sp, color = Color.Black)
                )
                drawText(
                    textLayoutResult = letter,
                    topLeft = Offset(p[3].x + 5f, p[3].y - 20f)
                )
                drawCircle(
                    color = Color.Black,
                    radius = 2.dp.toPx(),
                    center = Offset(p[3].x, p[3].y)
                )
                i += 1
            }
        }
    }
}
//контейнер для 1 к
@Composable
fun buttonStats(element: Float, textline: String, onElementChange: (Float)->Unit){
    Box(
        modifier = Modifier
            .width(200.dp)
            .wrapContentHeight()
            .clip(RoundedCornerShape(10.dp))
            .background(Yellow),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(8.dp)
        ){
            var res by remember{mutableStateOf("")}
            if (element == 0.2f){
                res = "E"
            }
            else if (element==0.4f){
                res = "D"
            }
            else if (element==0.6f){
                res = "C"
            }
            else if (element==0.8f){
                res = "B"
            }
            else if (element==1f){
                res = "A"
            }
            Text(
                text="$textline\n($res)",
                color = DarkPurple,
                fontSize = 13.sp,
                maxLines = 2,
                lineHeight = 16.sp,
                textAlign = TextAlign.Center,
                fontFamily = interFont,
                modifier = Modifier
                    .width(60.dp)
                    .height(50.dp)
                    .weight(1f)
                    .border(width = 3.dp, color = DarkPurple, shape = RoundedCornerShape(10.dp))
                    .padding(8.dp)
            )
            Button(
                shape = (RoundedCornerShape(10.dp)),
                colors = ButtonDefaults.buttonColors(
                    contentColor = Yellow,
                    disabledContentColor = Color.DarkGray,
                    disabledContainerColor = Color(0xFF8C8C8C),
                    containerColor = DarkPurple),
                border = BorderStroke(3.dp, color=Color.Black),
                modifier = Modifier
                    .size(50.dp)
                    .weight(1f),
                enabled = (element*10).roundToInt() <10,
                onClick = { onElementChange(((element + 0.2f)*10).roundToInt()/10f) },
                contentPadding = PaddingValues(0.dp),

            ){
                Text(text="+", fontSize = 14.sp, maxLines = 1)
            }
            Button(
                shape = (RoundedCornerShape(10.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DarkPurple,
                    contentColor = Yellow,
                    disabledContentColor = Color.DarkGray,
                    disabledContainerColor = Color(0xFF8C8C8C)),
                border = BorderStroke(3.dp, color=Color.Black),
                modifier = Modifier
                    .size(50.dp)
                    .weight(1f),
                enabled = (element*10).roundToInt() > 2,
                onClick = { onElementChange(((element - 0.2f)*10).roundToInt()/10f) },
                contentPadding = PaddingValues(0.dp),

                ){
                Text(text="-", fontSize = 14.sp, maxLines = 1)
            }

        }
    }
}
@Composable
fun containerForNotes(texxt: String){
    Text(
        modifier = Modifier
            .padding(start=8.dp,bottom=8.dp,end=8.dp)
            .fillMaxWidth()
            .border(width = 1.dp, color = DarkPurple, shape=RoundedCornerShape(3.dp))
            .padding(4.dp),
        text = "• $texxt",
        textDecoration = TextDecoration.Underline,
        color = DarkPurple,
        fontSize = 10.sp,
        fontFamily = interFont,
        style = TextStyle(
            lineHeight = 12.sp,
            platformStyle = PlatformTextStyle(includeFontPadding = false)
        )
    )
}
@Composable
fun Notes(st: String){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(top=510.dp,end=15.dp, start=215.dp)
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .wrapContentWidth()
                .wrapContentHeight()
                .clip(RoundedCornerShape(10.dp))
                .background(Yellow),
            contentAlignment = Alignment.TopStart
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth()
                        .border(width = 2.dp, color = DarkPurple, shape=RoundedCornerShape(3.dp))
                        .padding(4.dp),
                    text = "ИНТЕРЕСНЫЕ ФАКТЫ",
                    color = DarkPurple,
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center,
                    fontFamily = montserratFont,
                    style = TextStyle(
                        lineHeight = 12.sp,
                    )
                )
                containerForNotes("В 3-ей части у Джотаро внушительные габариты для школьника: в 17 лет его рост составляет 195 см при весе 82 кг.")
                containerForNotes("После событий 3-ей части Джотаро учился на морского биолога, а после событий четвёртой - защитил докторскую диссертацию")
                containerForNotes("Его кепка визуально сливается с волосами и переходит сзади в «рваный» силуэт - один из приёмов автора, вокруг которого до сих пор идут споры о крое кепки.")
            }
        }
    }
}
@Composable
@Preview(showBackground = true, showSystemUi = true)
fun statsforstand() {
    Row(
        modifier = Modifier
            .padding(start = 15.dp, top = 460.dp, end = 15.dp, bottom = 15.dp)
            .fillMaxSize(),
        horizontalArrangement = Arrangement.spacedBy(15.dp),
    ) {
        var standvals = remember { mutableStateListOf(1f, 1f, 1f, 1f, 1f, 0.6f) }
        Box(
            modifier = Modifier
                .wrapContentWidth()
                .wrapContentHeight()
                .clip(RoundedCornerShape(10.dp))
                .background(Yellow),
            contentAlignment = Alignment.TopEnd
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(2.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(bottom = 8.dp)
            ) {
                Text(
                    text = """ХАРАКТЕРИСТИКИ
                    |СТЕНДА""".trimMargin(),
                    fontSize = 14.sp,
                    fontFamily = montserratFont,
                    lineHeight = 18.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .padding(6.dp)
                        .border(width = 2.dp, color = DarkPurple, shape = RoundedCornerShape(10.dp))
                        .padding(8.dp),
                    color = DarkPurple,
                )
                graphForStand(
                    standvals,
                    modifier = Modifier
                        .size(180.dp),
                    DarkPurple
                )
                val abbrmeanings = """
                    PWR - Сила
                    SPD - Скорость
                    RNG - Радиус действия
                    DUR - Выносливость
                    PRE - Точность
                    DEV - Потенциал развития
                """.trimIndent()
                Text(
                    text = "$abbrmeanings",
                    color = DarkPurple,
                    fontSize = 11.sp,
                    maxLines = 15,
                    lineHeight = 14.sp,
                    fontFamily = interFont,
                    modifier = Modifier
                        .width(170.dp)
                        .border(width = 2.dp, color = DarkPurple, shape = RoundedCornerShape(10.dp))
                        .padding(5.dp)
                )
            }
        }
        Column(
            verticalArrangement = Arrangement.spacedBy(3.dp),
            modifier = Modifier.padding(start=5.dp)
        ) {
            var selectorforstats by remember { mutableStateOf(false) }
            var textforstats by remember { mutableStateOf(Icons.Default.KeyboardArrowDown) }
            Button(
                modifier = Modifier
                    .width(200.dp)
                    .wrapContentHeight(),
                shape = (RoundedCornerShape(10.dp)),
                contentPadding = PaddingValues(0.dp),
                onClick = {
                    selectorforstats = !selectorforstats
                    if (selectorforstats == false) {
                        textforstats = Icons.Default.KeyboardArrowDown
                    } else {
                        textforstats = Icons.Default.KeyboardArrowUp
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Yellow)
            ) {
                Text(
                    text = "ХАРАКТЕРИСТИКИ",
                    color = DarkPurple,
                    fontFamily = montserratFont,
                    fontSize = 12.sp,
                    maxLines = 1
                )
                Icon(
                    imageVector = textforstats,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 5.dp)
                        .size(20.dp),
                    tint = DarkPurple
                )
            }
            AnimatedVisibility(
                visible = selectorforstats,
                enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
                exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut()
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(color=DarkPurple)
                        .verticalScroll(rememberScrollState()).padding(bottom=48.dp)
                ) {
                    buttonStats(standvals[0], "DUR", { standvals[0] = it })
                    buttonStats(standvals[1], "PRE", { standvals[1] = it })
                    buttonStats(standvals[2], "DEV", { standvals[2] = it })
                    buttonStats(standvals[3], "PWR", { standvals[3] = it })
                    buttonStats(standvals[4], "SPD", { standvals[4] = it })
                    buttonStats(standvals[5], "RNG", { standvals[5] = it })
                }
            }
        }
    }
}
