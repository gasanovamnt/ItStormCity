package com.example.it_storm_city.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.width
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Shape
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialogDefaults.shape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.it_storm_city.R
import com.example.it_storm_city.viewModels.WeatherHistory
import com.example.it_storm_city.viewModels.WeatherUiState
import com.example.it_storm_city.viewModels.WeatherViewModel


@Composable
fun WeatherScreen() {
    val viewModel: WeatherViewModel = viewModel()
    val uiState by viewModel.uiState.observeAsState(WeatherUiState())

    var city by remember { mutableStateOf("") }
    var temperature by remember { mutableStateOf("") }

    WeatherContent(
        uiState = uiState,
        city = city,
        temperature = temperature,
        onCityChange = { city = it },
        onTemperatureChange = { temperature = it },
        onEvaluateClick = {
            viewModel.evaluateWeather(city, temperature)
            city = ""
            temperature = ""
        },
        onResetClick = viewModel::resetForm
    )
}

@Composable
private fun WeatherContent(
    uiState: WeatherUiState,
    city: String,
    temperature: String,
    onCityChange: (String) -> Unit,
    onTemperatureChange: (String) -> Unit,
    onEvaluateClick: () -> Unit,
    onResetClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(7.dp),
    ) {
        Text(text = "Погода", color = Color.White, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(16.dp))

        if (uiState.isEvaluated && uiState.currentCity != null && uiState.currentAssessment != null) {
            WeatherResultCard(
                city = uiState.currentCity,
                temperature = uiState.currentTemperature ?: 0,
                assessment = uiState.currentAssessment,
                onResetClick = onResetClick
            )
        } else {
            WeatherInputForm(
                city = city,
                temperature = temperature,
                onCityChange = onCityChange,
                onTemperatureChange = onTemperatureChange,
                onEvaluateClick = onEvaluateClick
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text(text = "Недавно вы искали:", color = Color.White)
        Spacer(modifier = Modifier.height(8.dp))

        WeatherHistoryList(history = uiState.history)
    }
}

@Composable
private fun WeatherInputForm(
    city: String,
    temperature: String,
    onCityChange: (String) -> Unit,
    onTemperatureChange: (String) -> Unit,
    onEvaluateClick: () -> Unit
) {
    Column {
        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = city,
            onValueChange = onCityChange,
            label = { Text("Город")},
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Black,
                unfocusedContainerColor = Color.Black,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        TextField(
            modifier = Modifier.fillMaxWidth(),
            value = temperature,
            onValueChange = onTemperatureChange,
            label = { Text("Температура (°C)") },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Black,
                unfocusedContainerColor = Color.Black,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            modifier = Modifier.align(Alignment.End),
            onClick = onEvaluateClick,
            enabled = city.isNotBlank() && temperature.isNotBlank(),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(id = R.color.enabled_btn),
                contentColor = colorResource(id = R.color.enabled_btn_text),
                disabledContainerColor = colorResource(id = R.color.disabled_btn),
                disabledContentColor = colorResource(id = R.color.disabled_btn_text)
            ),
            shape = RoundedCornerShape(4.dp),
        ) {
            Text("Оценить")
        }
    }
}


@Preview
@Composable
private fun Weatherresult() {
    WeatherResultCard("Москва", 5, "холодно", {})
}


@Composable
private fun WeatherResultCard(
    city: String,
    temperature: Int,
    assessment: String,
    onResetClick: () -> Unit
) {
    Column() {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            colors = CardDefaults.cardColors(containerColor = colorResource(R.color.card_color))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Card(
                        modifier = Modifier
                            .border(1.dp, colorResource(id = R.color.city_border_color), shape = RoundedCornerShape(4.dp)),
                        colors = CardDefaults.cardColors(containerColor = colorResource(R.color.card_color))
                    ) {
                        Text(
                            modifier = Modifier.padding(6.dp),
                            text = city.uppercase(),
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Image(
                        painter = painterResource(R.drawable.ic_leading_element),
                        contentDescription = ""
                    )
                    Text(
                        text = "${if (temperature > 0) "+" else ""}${temperature}°C",
                        color = Color.White,
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                    )

                }

                Spacer(modifier = Modifier.height(8.dp))
                Divider(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Сейчас в г. $city $assessment",
                    color = Color.White,
                    fontSize = 16.sp
                )
                Spacer(modifier = Modifier.height(16.dp))

            }
        }
        Button(
            modifier = Modifier.align(Alignment.End),
            onClick = onResetClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = Color.Black
            ),
            shape = RoundedCornerShape(4.dp),
        ) {
            Text("Сделать новый запрос")
        }
    }
}

@Composable
private fun WeatherHistoryList(history: List<WeatherHistory>) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        if (history.isEmpty()) {
            item {
                Text(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.Gray, shape = RoundedCornerShape(6.dp))
                        .padding(8.dp),
                    text = "здесь появятся ваши предыдущие запросы",
                    textAlign = TextAlign.Start,
                    color = Color.White,
                    fontSize = 14.sp
                )
            }
        } else {
            items(history.reversed()) { item ->
                HistoryItem(item = item)
            }
        }
    }
}

@Composable
private fun HistoryItem(item: WeatherHistory) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = colorResource(R.color.card_color)),
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card(
                modifier = Modifier
                    .border(1.dp, colorResource(id = R.color.city_border_color), shape = RoundedCornerShape(4.dp)),
                colors = CardDefaults.cardColors(containerColor = colorResource(R.color.card_color))
            ) {
                Text(
                    modifier = Modifier.padding(6.dp),
                    text = item.city.uppercase(),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            Row {

                Image(
                    painter = painterResource(R.drawable.ic_leading_element),
                    contentDescription = ""
                )
                Text(
                    text = "${if (item.temperature > 0) "+" else ""}${item.temperature}°C",
                    color = Color.White,
                    fontSize = 14.sp
                )
            }

        }
        Spacer(modifier = Modifier.height(8.dp))
    }
    Spacer(modifier = Modifier.padding(6.dp))
}