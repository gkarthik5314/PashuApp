package com.example.pashuapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.shape.CircleShape
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.saveable.rememberSaveable
import android.content.Context
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.ui.draw.clip



val savedMilkHistory = mutableStateListOf<String>()



fun saveMilkHistory(
    context: Context,
    history: List<String>
) {

    val sharedPreferences =
        context.getSharedPreferences(
            "MilkHistory",
            Context.MODE_PRIVATE
        )

    sharedPreferences.edit()
        .putStringSet(
            "history",
            history.toSet()
        )
        .apply()
}

fun loadMilkHistory(
    context: Context
): MutableList<String> {

    val sharedPreferences =
        context.getSharedPreferences(
            "MilkHistory",
            Context.MODE_PRIVATE
        )

    return sharedPreferences
        .getStringSet(
            "history",
            emptySet()
        )
        ?.toMutableList()
        ?: mutableListOf()
}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            Surface(
                modifier = Modifier.fillMaxSize(),
                color = Color.White
            ) {

                var isLoggedIn by remember {
                    mutableStateOf(false)
                }

                var currentScreen = remember {
                    mutableStateOf("menu")
                }

                if (!isLoggedIn) {

                    HomeScreen(
                        onLoginClick = {
                            isLoggedIn = true
                        }
                    )

                } else {

                    when (currentScreen.value) {

                        "menu" -> {
                            MainMenuScreen(currentScreen)
                        }

                        "feed" -> {
                            FeedCalculatorScreen(
                                onBack = {
                                    currentScreen.value = "menu"
                                }
                            )
                        }

                        "health" -> {
                            CattleHealthScreen(
                                onBack = {
                                    currentScreen.value = "menu"
                                }
                            )
                        }

                        "milk" -> {
                            MilkTrackerScreen(
                                onBack = {
                                    currentScreen.value = "menu"
                                }
                            )
                        }

                        "expense" -> {
                            ExpenseTrackerScreen(
                                onBack = {
                                    currentScreen.value = "menu"
                                }
                            )
                        }
                    }

                }
            }
        }
    }
}
@Composable
fun HomeScreen(onLoginClick: () -> Unit) {

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(id = R.drawable.farm_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // LOGO + APP NAME
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(id = R.drawable.pashu_logo),
                    contentDescription = null,
                    modifier = Modifier.size(55.dp)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Column {

                    Text(
                        text = "Pashu App",
                        fontSize = 34.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF1B4332)
                    )

                    Text(
                        text = "Smart Farming Assistant",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF2D6A4F)
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                },

                textStyle = LocalTextStyle.current.copy(
                    color = Color.Black,
                    fontSize = 18.sp
                ),

                label = {
                    Text(
                        "Email or Phone Number",
                        color = Color.Black,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                },

                modifier = Modifier.fillMaxWidth(),

                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Black,
                    unfocusedBorderColor = Color.Black,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedLabelColor = Color.Black,
                    unfocusedLabelColor = Color.Black,
                    cursorColor = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(22.dp))

            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                },

                textStyle = LocalTextStyle.current.copy(
                    color = Color.Black,
                    fontSize = 18.sp
                ),

                label = {
                    Text(
                        "Password",
                        color = Color.Black,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                },

                modifier = Modifier.fillMaxWidth(),

                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Black,
                    unfocusedBorderColor = Color.Black,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedLabelColor = Color.Black,
                    unfocusedLabelColor = Color.Black,
                    cursorColor = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "Forgot Password?",
                color = Color(0xFF00008B),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.End)
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    onLoginClick()
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2E7D32)
                )
            ) {

                Text(
                    text = "Login",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = { },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1B4332)
                )
            ) {

                Text(
                    text = "Sign Up",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}
@Composable
fun CattleHealthScreen(onBack: () -> Unit) {

    val context = LocalContext.current

    var temperature by remember {
        mutableStateOf("")
    }

    var isFahrenheit by remember {
        mutableStateOf(true)
    }

    var showResult by remember {
        mutableStateOf(false)
    }

    var statusTitle by remember {
        mutableStateOf("")
    }

    var statusMessage by remember {
        mutableStateOf("")
    }

    var emergencyText by remember {
        mutableStateOf("")
    }

    var advice1 by remember {
        mutableStateOf("")
    }

    var advice2 by remember {
        mutableStateOf("")
    }

    var mainColor by remember {
        mutableStateOf(Color(0xFF2E7D32))
    }

    var lightColor by remember {
        mutableStateOf(Color(0xFFE8F5E9))
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(id = R.drawable.health_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White.copy(alpha = 0.65f))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {

                IconButton(
                    onClick = {
                        onBack()
                    }
                ) {

                    Text(
                        text = "←",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(id = R.drawable.image_495),
                    contentDescription = null,
                    modifier = Modifier.size(42.dp)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = "Cattle Health Monitor",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.Black
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "°C",
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.width(6.dp))

                Switch(
                    checked = isFahrenheit,
                    onCheckedChange = {
                        isFahrenheit = it
                    }
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = "°F",
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Card(
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.92f)
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    OutlinedTextField(
                        value = temperature,
                        onValueChange = {
                            temperature = it
                        },

                        modifier = Modifier.fillMaxWidth(),

                        label = {
                            Text(
                                if (isFahrenheit)
                                    "Enter Temperature (°F)"
                                else
                                    "Enter Temperature (°C)"
                            )
                        }
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {

                            val temp = temperature.toDoubleOrNull()

                            if (temp != null) {

                                if (
                                    temp in 38.0..39.3 ||
                                    temp in 100.0..102.8
                                ) {

                                    statusTitle = "✅ HEALTHY STATUS"
                                    statusMessage = "NORMAL CONDITION"

                                    emergencyText =
                                        "Cattle health is stable"

                                    advice1 =
                                        "🥛 Feed properly and provide clean water"

                                    advice2 =
                                        "🩺 Continue regular monitoring"

                                    mainColor =
                                        Color(0xFF2E7D32)

                                    lightColor =
                                        Color(0xFFE8F5E9)

                                } else if (
                                    temp in 37.0..37.9 ||
                                    temp == 40.0 ||
                                    temp in 98.0..99.9 ||
                                    temp in 103.0..104.0
                                ) {

                                    statusTitle = "🤒 FEVER ALERT"
                                    statusMessage = "FEVER DETECTED"

                                    emergencyText =
                                        "Immediate care required"

                                    advice1 =
                                        "💊 Give treatment and increase water intake"

                                    advice2 =
                                        "🩺 Monitor cattle regularly"

                                    mainColor =
                                        Color(0xFFF57C00)

                                    lightColor =
                                        Color(0xFFFFF3E0)

                                } else {

                                    statusTitle = "🚨 EMERGENCY ALERT"
                                    statusMessage = "CRITICAL CONDITION"

                                    emergencyText =
                                        "Immediate action required!"

                                    advice1 =
                                        "🏥 Contact Veterinary Doctor Immediately"

                                    advice2 =
                                        "💉 Emergency treatment required"

                                    mainColor =
                                        Color(0xFFD50000)

                                    lightColor =
                                        Color(0xFFFFEBEE)
                                }

                                showResult = true
                            }
                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),

                        shape = RoundedCornerShape(18.dp),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = mainColor
                        )
                    ) {

                        Text(
                            text = "Check Health",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
@Composable
fun FeedCalculatorScreen(onBack: () -> Unit) {

    var weight by remember {
        mutableStateOf("")
    }

    var result by remember {
        mutableStateOf("")
    }

    var requiredFeed by remember {
        mutableStateOf("0.0 kg")
    }

    var greenGrass by remember {
        mutableStateOf("0.0 kg")
    }

    var dryFeed by remember {
        mutableStateOf("0.0 kg")
    }

    var waterRequired by remember {
        mutableStateOf("0.0 liters")
    }

    var mineralMix by remember {
        mutableStateOf("0.0 kg")
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(id = R.drawable.health_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White.copy(alpha = 0.70f))
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {

                IconButton(
                    onClick = {
                        onBack()
                    }
                ) {

                    Text(
                        text = "←",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "🌾 Feed Calculator",
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF1B4332)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Calculate cattle feed requirement easily",
                fontSize = 15.sp,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(25.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 10.dp
                ),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.95f)
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    OutlinedTextField(
                        value = weight,
                        onValueChange = {
                            weight = it
                        },

                        modifier = Modifier.fillMaxWidth(),

                        label = {
                            Text("Enter Cow Weight (kg)")
                        },

                        shape = RoundedCornerShape(16.dp)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = {

                            val w = weight.toDoubleOrNull()

                            if (w != null) {

                                val feed = w * 0.03
                                val grass = w * 0.025
                                val dry = w * 0.02
                                val water = w * 0.08
                                val mineral = w * 0.005

                                requiredFeed =
                                    "${String.format("%.1f", feed)} kg"

                                greenGrass =
                                    "${String.format("%.1f", grass)} kg"

                                dryFeed =
                                    "${String.format("%.1f", dry)} kg"

                                waterRequired =
                                    "${String.format("%.1f", water)} liters"

                                mineralMix =
                                    "${String.format("%.1f", mineral)} kg"

                                result = "show"

                            } else {

                                result = ""
                            }
                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),

                        shape = RoundedCornerShape(16.dp),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF2E7D32)
                        )
                    ) {

                        Text(
                            text = "Calculate Feed",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            if (result.isNotEmpty()) {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.95f)
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 12.dp
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .background(
                                        Color(0xFF2E7D32),
                                        CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {

                                Text(
                                    text = "🌿",
                                    fontSize = 24.sp
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Text(
                                text = "Smart Feed Recommendation",
                                fontSize = 22.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF1B4332)
                            )
                        }

                        Spacer(modifier = Modifier.height(22.dp))

                        FeedItemCard(
                            icon = "🌾",
                            title = "Required Feed / Day",
                            value = requiredFeed,
                            valueColor = Color(0xFF2E7D32)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        FeedItemCard(
                            icon = "🌿",
                            title = "Green Grass",
                            value = greenGrass,
                            valueColor = Color(0xFF43A047)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        FeedItemCard(
                            icon = "🥜",
                            title = "Dry Feed",
                            value = dryFeed,
                            valueColor = Color(0xFFFB8C00)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        FeedItemCard(
                            icon = "💧",
                            title = "Water Required",
                            value = waterRequired,
                            valueColor = Color(0xFF1E88E5)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        FeedItemCard(
                            icon = "🧂",
                            title = "Mineral Mix",
                            value = mineralMix,
                            valueColor = Color(0xFF8E24AA)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}
@Composable
fun FeedItemCard(
    icon: String,
    title: String,
    value: String,
    valueColor: Color
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = icon,
                    fontSize = 28.sp
                )

                Spacer(modifier = Modifier.width(14.dp))

                Text(
                    text = title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )
            }

            Text(
                text = value,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = valueColor
            )
        }
    }
}

@Composable
fun SuggestedFeedItem(
    emoji: String,
    name: String
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = emoji,
            fontSize = 42.sp
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = name,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium
        )
    }
}
@Composable
fun MilkTrackerScreen(onBack: () -> Unit) {

    val context = LocalContext.current

    var morningMilk by rememberSaveable {
        mutableStateOf("")
    }

    var eveningMilk by rememberSaveable {
        mutableStateOf("")
    }

    var milkQuality by rememberSaveable {
        mutableStateOf("")
    }

    var result by rememberSaveable {
        mutableStateOf("")
    }

    val milkHistory = remember {
        mutableStateListOf<String>()
    }

    LaunchedEffect(Unit) {
        milkHistory.clear()
        milkHistory.addAll(loadMilkHistory(context))
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(id = R.drawable.farm_bg),
            contentDescription = "Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.35f
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(18.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {

                IconButton(
                    onClick = {
                        onBack()
                    }
                ) {

                    Text(
                        text = "←",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Image(
                painter = painterResource(id = R.drawable.milk_can),
                contentDescription = "Milk Can",
                modifier = Modifier.size(90.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Milk Production Tracker",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F3D2E)
            )

            Text(
                text = "Track daily milk production & quality",
                fontSize = 15.sp,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(25.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xF2FFFFFF)
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 10.dp
                )
            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    OutlinedTextField(
                        value = morningMilk,
                        onValueChange = {
                            morningMilk = it
                        },

                        label = {
                            Text("🌅 Morning Milk (Litres)")
                        },

                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(16.dp),

                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF2E7D32),
                            unfocusedBorderColor = Color.Gray
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = eveningMilk,
                        onValueChange = {
                            eveningMilk = it
                        },

                        label = {
                            Text("🌙 Evening Milk (Litres)")
                        },

                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(16.dp),

                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF2E7D32),
                            unfocusedBorderColor = Color.Gray
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = milkQuality,
                        onValueChange = {
                            milkQuality = it
                        },

                        label = {
                            Text("🧪 Milk Quality")
                        },

                        placeholder = {
                            Text("Excellent / Good / Average")
                        },

                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(16.dp),

                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF2E7D32),
                            unfocusedBorderColor = Color.Gray
                        )
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    Button(
                        onClick = {

                            val morning =
                                morningMilk.toDoubleOrNull() ?: 0.0

                            val evening =
                                eveningMilk.toDoubleOrNull() ?: 0.0

                            val total = morning + evening

                            result =
                                """
🌅 Morning : $morning L

🌙 Evening : $evening L

📦 Total : $total L

🧪 Quality : $milkQuality
                                """.trimIndent()

                            val historyItem =
                                """
📅 Previous Day Report

🌅 Morning : $morning L
🌙 Evening : $evening L
📦 Total : $total L
🧪 Quality : $milkQuality
                                """.trimIndent()

                            milkHistory.add(0, historyItem)

                            saveMilkHistory(
                                context,
                                milkHistory
                            )

                            morningMilk = ""
                            eveningMilk = ""
                            milkQuality = ""
                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp),

                        shape = RoundedCornerShape(18.dp),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF1B8E3E)
                        )
                    ) {

                        Text(
                            text = "🥛 Track Milk",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            if (result.isNotEmpty()) {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xF2FFFFFF)
                    )
                ) {

                    Text(
                        text = result,
                        modifier = Modifier.padding(20.dp),
                        fontSize = 18.sp,
                        lineHeight = 30.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF0F3D2E)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xEFFFFFFF)
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 8.dp
                )
            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    Text(
                        text = "📜 Previous Milk History",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B4332)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    if (milkHistory.isEmpty()) {

                        Text(
                            text = "No milk history available",
                            fontSize = 16.sp,
                            color = Color.Gray
                        )
                    }

                    milkHistory.forEach { item ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 14.dp),

                            shape = RoundedCornerShape(18.dp),

                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFF8FFF5)
                            ),

                            elevation = CardDefaults.cardElevation(
                                defaultElevation = 6.dp
                            )
                        ) {

                            Text(
                                text = item,

                                modifier = Modifier.padding(18.dp),

                                fontSize = 17.sp,

                                lineHeight = 28.sp,

                                fontWeight = FontWeight.Medium,

                                color = Color(0xFF1B4332)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}
@Composable
fun ExpenseTrackerScreen(onBack: () -> Unit) {

    val context = LocalContext.current

    val sharedPreferences =
        context.getSharedPreferences(
            "ExpenseData",
            Context.MODE_PRIVATE
        )

    var feedCost by remember {
        mutableStateOf("")
    }

    var medicineCost by remember {
        mutableStateOf("")
    }

    var workerCost by remember {
        mutableStateOf("")
    }

    var totalExpense by remember {
        mutableStateOf(
            sharedPreferences.getFloat("todayExpense", 0f)
        )
    }

    var weekExpense by remember {
        mutableStateOf(
            sharedPreferences.getFloat("weekExpense", 0f)
        )
    }

    var monthExpense by remember {
        mutableStateOf(
            sharedPreferences.getFloat("monthExpense", 0f)
        )
    }

    var expenseHistory by remember {
        mutableStateOf(
            sharedPreferences.getStringSet(
                "history",
                emptySet()
            )!!.toList()
        )
    }

    val income = 120f

    val profit = income - totalExpense

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(id = R.drawable.farm_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Color.White.copy(alpha = 0.40f)
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {

            Spacer(modifier = Modifier.height(10.dp))

            // TOP BAR
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp),

                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {

                IconButton(
                    onClick = {
                        onBack()
                    }
                ) {

                    Text(
                        text = "←",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "💰 Expense Tracker",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF14332E)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // INPUT CARD
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.92f)
                )
            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    OutlinedTextField(
                        value = feedCost,
                        onValueChange = {
                            feedCost = it
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text("🌾 Feed Cost")
                        },
                        shape = RoundedCornerShape(18.dp)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    OutlinedTextField(
                        value = medicineCost,
                        onValueChange = {
                            medicineCost = it
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text("💊 Medicine Cost")
                        },
                        shape = RoundedCornerShape(18.dp)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    OutlinedTextField(
                        value = workerCost,
                        onValueChange = {
                            workerCost = it
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text("👷 Worker Cost")
                        },
                        shape = RoundedCornerShape(18.dp)
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Button(
                        onClick = {

                            val total =
                                (feedCost.toFloatOrNull() ?: 0f) +
                                        (medicineCost.toFloatOrNull() ?: 0f) +
                                        (workerCost.toFloatOrNull() ?: 0f)

                            totalExpense = total
                            weekExpense += total
                            monthExpense += total

                            val date =
                                SimpleDateFormat(
                                    "dd MMM yyyy",
                                    Locale.getDefault()
                                ).format(Date())

                            val newItem =
                                "$date - ₹$total"

                            expenseHistory =
                                listOf(newItem) + expenseHistory

                            sharedPreferences.edit()
                                .putFloat(
                                    "todayExpense",
                                    totalExpense
                                )
                                .putFloat(
                                    "weekExpense",
                                    weekExpense
                                )
                                .putFloat(
                                    "monthExpense",
                                    monthExpense
                                )
                                .putStringSet(
                                    "history",
                                    expenseHistory.toSet()
                                )
                                .apply()
                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(58.dp),

                        shape = RoundedCornerShape(18.dp),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF7B1FA2)
                        )
                    ) {

                        Text(
                            text = "Calculate Expense",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // STATS
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.spacedBy(10.dp)
            ) {

                StatCard(
                    title = "Today",
                    value = "₹$totalExpense",
                    modifier = Modifier.weight(1f)
                )

                StatCard(
                    title = "This Week",
                    value = "₹$weekExpense",
                    modifier = Modifier.weight(1f)
                )

                StatCard(
                    title = "This Month",
                    value = "₹$monthExpense",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            // TOTAL CARD
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF7B1FA2)
                )
            ) {

                Column(
                    modifier = Modifier.padding(22.dp)
                ) {

                    Text(
                        text = "Total Expense",
                        color = Color.White,
                        fontSize = 22.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "₹$totalExpense",
                        color = Color.White,
                        fontSize = 42.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // PROFIT CARD
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.92f)
                )
            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    Text(
                        text = "📈 Profit Overview",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement =
                            Arrangement.SpaceEvenly
                    ) {

                        ProfitItem(
                            title = "Income",
                            value = "₹$income"
                        )

                        ProfitItem(
                            title = "Expense",
                            value = "₹$totalExpense"
                        )

                        ProfitItem(
                            title = "Profit",
                            value = "₹$profit"
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // HISTORY CARD
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.92f)
                )
            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    Text(
                        text = "🕘 Expense History",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    expenseHistory.take(10).forEach {

                        Text(
                            text = it,
                            fontSize = 18.sp,
                            modifier = Modifier.padding(6.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
fun StatCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.90f)
        )
    ) {

        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = value,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0B3D2E)
            )
        }
    }
}

@Composable
fun ProfitItem(
    title: String,
    value: String
) {

    Column(
        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = value,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2E7D32)
        )
    }
}
@Composable
fun MainMenuScreen(currentScreen: MutableState<String>) {

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        // NEW BACKGROUND IMAGE
        Image(
            painter = painterResource(id = R.drawable.new_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // DARK OVERLAY
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Color.Black.copy(alpha = 0.35f)
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // PASHU APP LOGO
            Image(
                painter = painterResource(id = R.drawable.pashu_logo),
                contentDescription = null,
                modifier = Modifier
                    .size(100.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // APP NAME WITH ICON
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(id = R.drawable.pashu_logo),
                    contentDescription = null,
                    modifier = Modifier.size(42.dp)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = "Pashu App",
                    fontSize = 38.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // SUBTITLE
            Text(
                text = "Smart Farming Assistant",
                fontSize = 18.sp,
                color = Color(0xFFE8F5E9),
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(45.dp))

            // FEED CALCULATOR
            Button(
                onClick = {
                    currentScreen.value = "feed"
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp),

                shape = RoundedCornerShape(20.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xCC1B4332)
                )
            ) {

                Text(
                    text = "🌾 Feed Calculator",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            // CATTLE HEALTH
            Button(
                onClick = {
                    currentScreen.value = "health"
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp),

                shape = RoundedCornerShape(20.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xCC1B4332)
                )
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.image_495),
                        contentDescription = null,
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(
                        text = "Cattle Health",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // MILK TRACKER
            Button(
                onClick = {
                    currentScreen.value = "milk"
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp),

                shape = RoundedCornerShape(20.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xCC1B4332)
                )
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.milk_tracker_icon),
                        contentDescription = null,
                        modifier = Modifier.size(34.dp)
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(
                        text = "Milk Tracker",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // EXPENSE TRACKER
            Button(
                onClick = {
                    currentScreen.value = "expense"
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp),

                shape = RoundedCornerShape(20.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xCC1B4332)
                )
            ) {

                Text(
                    text = "💰 Expense Tracker",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}
@Composable
fun ModernMenuButton(text: String) {

    Button(
        onClick = { },

        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp),

        shape = RoundedCornerShape(20.dp),

        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xCC1B4332)
        )
    ) {

        Text(
            text = text,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}
@Composable
fun VeterinaryHospitalCard(
    hospitalName: String,
    phone: String,
    location: String,
    mapQuery: String,
    color: Color
) {

    val context = LocalContext.current

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.95f)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Text(
                text = "🏥 $hospitalName",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable {

                    val intent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse(
                            "google.navigation:q=$mapQuery"
                        )
                    )

                    intent.setPackage(
                        "com.google.android.apps.maps"
                    )

                    context.startActivity(intent)
                }
            ) {

                Text(
                    text = "📍",
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = location,
                    fontSize = 15.sp,
                    color = Color.Red,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "📞 $phone",
                fontSize = 15.sp,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {

                    val intent = Intent(
                        Intent.ACTION_DIAL,
                        Uri.parse("tel:$phone")
                    )

                    context.startActivity(intent)
                },

                modifier = Modifier.fillMaxWidth(),

                colors = ButtonDefaults.buttonColors(
                    containerColor = color
                ),

                shape = RoundedCornerShape(14.dp)
            ) {

                Text(
                    text = "Call Hospital",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}