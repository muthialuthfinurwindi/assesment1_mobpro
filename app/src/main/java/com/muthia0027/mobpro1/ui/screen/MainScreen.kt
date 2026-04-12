package com.muthia0027.mobpro1.ui.screen

 import android.content.Context
 import android.content.Intent
 import android.content.res.Configuration
 import androidx.compose.foundation.Image
 import androidx.compose.foundation.layout.Arrangement
 import androidx.compose.foundation.layout.Box
 import androidx.compose.foundation.layout.Column
 import androidx.compose.foundation.layout.Row
 import androidx.compose.foundation.layout.Spacer
 import androidx.compose.foundation.layout.fillMaxSize
 import androidx.compose.foundation.layout.fillMaxWidth
 import androidx.compose.foundation.layout.height
 import androidx.compose.foundation.layout.padding
 import androidx.compose.foundation.layout.width
 import androidx.compose.foundation.layout.wrapContentWidth
 import androidx.compose.foundation.rememberScrollState
 import androidx.compose.foundation.shape.RoundedCornerShape
 import androidx.compose.foundation.text.KeyboardOptions
 import androidx.compose.foundation.verticalScroll
 import androidx.compose.material.icons.Icons
 import androidx.compose.material.icons.outlined.Info
 import androidx.compose.material3.Button
 import androidx.compose.material3.Card
 import androidx.compose.material3.CardDefaults
 import androidx.compose.material3.DropdownMenu
 import androidx.compose.material3.DropdownMenuItem
 import androidx.compose.material3.ExperimentalMaterial3Api
 import androidx.compose.material3.HorizontalDivider
 import androidx.compose.material3.Icon
 import androidx.compose.material3.IconButton
 import androidx.compose.material3.MaterialTheme
 import androidx.compose.material3.OutlinedButton
 import androidx.compose.material3.OutlinedTextField
 import androidx.compose.material3.OutlinedTextFieldDefaults
 import androidx.compose.material3.RadioButton
 import androidx.compose.material3.Scaffold
 import androidx.compose.material3.Text
 import androidx.compose.material3.TopAppBar
 import androidx.compose.material3.TopAppBarDefaults
 import androidx.compose.runtime.Composable
 import androidx.compose.runtime.getValue
 import androidx.compose.runtime.mutableFloatStateOf
 import androidx.compose.runtime.mutableStateOf
 import androidx.compose.runtime.remember
 import androidx.compose.runtime.saveable.rememberSaveable
 import androidx.compose.runtime.setValue
 import androidx.compose.ui.Alignment
 import androidx.compose.ui.Modifier
 import androidx.compose.ui.draw.clip
 import androidx.compose.ui.graphics.Color
 import androidx.compose.ui.layout.ContentScale
 import androidx.compose.ui.platform.LocalContext
 import androidx.compose.ui.res.painterResource
 import androidx.compose.ui.res.stringResource
 import androidx.compose.ui.text.font.FontWeight
 import androidx.compose.ui.text.input.KeyboardType
 import androidx.compose.ui.text.style.TextAlign
 import androidx.compose.ui.tooling.preview.Preview
 import androidx.compose.ui.unit.dp
 import androidx.compose.ui.unit.sp
 import androidx.navigation.NavHostController
 import androidx.navigation.compose.rememberNavController
 import com.muthia0027.mobpro1.R
 import com.muthia0027.mobpro1.navigation.Screen
 import com.muthia0027.mobpro1.ui.theme.Mobpro1Theme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavHostController) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.app_name)) },
                actions = {
                    IconButton(onClick = {
                        navController.navigate(Screen.About.route)
                    }) {
                        Icon(
                            imageVector = Icons.Outlined.Info,
                            contentDescription = stringResource(R.string.intro)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF3d85c6),
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        ScreenContent(Modifier.padding(innerPadding))
    }
}

    @Composable
    fun ScreenContent(modifier: Modifier = Modifier) {

        val context = LocalContext.current

        var jarak by rememberSaveable { mutableStateOf("") }
        var harga by rememberSaveable { mutableStateOf("") }

        var isMotor by rememberSaveable { mutableStateOf(true) }
        var kondisi by rememberSaveable { mutableStateOf("Lancar") }

        var jarakError by rememberSaveable { mutableStateOf(false) }
        var hargaError by rememberSaveable { mutableStateOf(false) }

        var bbm by rememberSaveable { mutableFloatStateOf(0f) }
        var total by rememberSaveable { mutableFloatStateOf(0f) }

        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // BANNER IMAGE
            Image(
                painter = painterResource(id = R.drawable.logo_mobpro),
                contentDescription = "logo",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentWidth(Alignment.CenterHorizontally)
                    .height(180.dp)
                    .clip(RoundedCornerShape(16.dp))
            )

            Spacer(modifier = Modifier.height(12.dp))


            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFE5F4FB)
                )
            ) {

                Column(
                    modifier = Modifier
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Text(
                        text = "Calculate Your Travel Cost",
                        style = MaterialTheme.typography.titleMedium
                    )

                    // INPUT JARAK
                    Column {
                        Text(text = stringResource(R.string.jarak))
                        OutlinedTextField(
                            value = jarak,
                            onValueChange = { jarak = it },
                            isError = jarakError,
                            supportingText = { ErrorHint(jarakError) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White
                            )
                        )
                    }

                    // INPUT HARGA
                    Column {
                        Text(text = stringResource(R.string.harga_bbm))
                        OutlinedTextField(
                            value = harga,
                            onValueChange = { harga = it },
                            isError = hargaError,
                            supportingText = { ErrorHint(hargaError) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White
                            )
                        )
                    }

                    // RADIO BUTTON
                    Text(text = stringResource(R.string.JenisKendaraan))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(selected = isMotor, onClick = { isMotor = true })
                        Text(text = stringResource(R.string.motor))

                        Spacer(modifier = Modifier.width(16.dp))

                        RadioButton(selected = !isMotor, onClick = { isMotor = false })
                        Text(text = stringResource(R.string.mobil))
                    }

                    // DROPDOWN
                    Text(text = stringResource(R.string.kondisi))

                    var expanded by remember { mutableStateOf(false) }
                    val options = listOf("Lancar", "Macet")

                    Box {
                        OutlinedButton(onClick = { expanded = true }) {
                            Text(kondisi)
                        }

                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            options.forEach {
                                DropdownMenuItem(
                                    text = { Text(it) },
                                    onClick = {
                                        kondisi = it
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }

                    // BUTTON
                    Button(
                        onClick = {
                            jarakError = jarak.isEmpty() || jarak == "0"
                            hargaError = harga.isEmpty() || harga == "0"

                            if (jarakError || hargaError) return@Button

                            val konsumsi = if (isMotor) 40f else 12f
                            val faktor = if (kondisi == "Macet") 1.2f else 1.0f

                            bbm = (jarak.toFloat() / konsumsi) * faktor
                            total = bbm * harga.toFloat()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(stringResource(R.string.hitung))
                    }

                    Button(
                        onClick = {
                            jarak = ""
                            harga = ""
                            bbm = 0f
                            total = 0f
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(stringResource(R.string.reset))
                    }

                }
            }
            // HASIL
            if (total != 0f) {

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFE5F4FB)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        Text(
                            text = stringResource(R.string.estimasi),
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )

                        HorizontalDivider()

                        Text(
                            text = "Distance: $jarak km",
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Text(
                            text = "Fuel Price: Rp $harga",
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Text(
                            text = "Vehicle Type: ${if (isMotor) "Motorcycle" else "Car"}",
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Text(
                            text = "Road Condition: $kondisi",
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Text(
                            text = "Fuel Needed: %.2f L".format(bbm),
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Text(
                            text = "Total Cost: Rp %.0f".format(total),
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold // biar total lebih standout
                        )

                        val message = """
                        Distance: $jarak km
                        Fuel Price: Rp $harga
                        Vehicle Type: ${if (isMotor) "Motorcycle" else "Car"}
                        Road Condition: $kondisi
                        Fuel Needed: %.2f L
                        Total Cost: Rp %.0f
                        """.format(bbm, total)

                        Button(
                            onClick = { shareData(context, message) },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(text = stringResource(R.string.bagikan))
                        }
                    }
                }
            }
        }
    }

// ERROR TEXT
@Composable
fun ErrorHint(isError: Boolean) {
    if (isError) {
        Text(
            text = stringResource(R.string.input_invalid),
            color = Color.Red,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

private fun shareData(context: Context, message: String) {
    val shareIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, message)
    }
    if (shareIntent.resolveActivity(context.packageManager) != null) {
        context.startActivity(shareIntent)
    }
}

@Preview(showBackground = true)
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun MainScreenPreview() {
    Mobpro1Theme {
        MainScreen(rememberNavController())
    }
}