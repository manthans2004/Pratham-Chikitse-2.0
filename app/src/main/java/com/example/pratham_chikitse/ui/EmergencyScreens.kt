package com.example.pratham_chikitse.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.PestControl
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Sick
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.Water
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.pratham_chikitse.data.Emergency
import com.example.pratham_chikitse.data.EmergencyRepository
import com.example.pratham_chikitse.tts.TTSManager
import com.example.pratham_chikitse.ui.theme.EmergencyRed
import com.example.pratham_chikitse.ui.theme.EmergencyRedContainer
import com.example.pratham_chikitse.ui.theme.SafetyGreen
import com.example.pratham_chikitse.ui.theme.White

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    val emergencies = remember { EmergencyRepository.getEmergencies() }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pratham-Chikitse (First-Aid)", color = White, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = EmergencyRed)
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { navController.navigate("hospitals") },
                containerColor = SafetyGreen,
                contentColor = White
            ) {
                Icon(Icons.Default.LocationOn, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Hospitals")
            }
        }
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(12.dp),
            modifier = Modifier.padding(padding).fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(emergencies) { emergency ->
                EmergencyTile(emergency) {
                    navController.navigate("detail/${emergency.id}")
                }
            }
        }
    }
}

@Composable
fun EmergencyTile(emergency: Emergency, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = EmergencyRedContainer),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            val icon = getEmergencyIcon(emergency.id)
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = EmergencyRed
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = emergency.titleEn,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                textAlign = TextAlign.Center,
                color = EmergencyRed,
                lineHeight = 20.sp
            )
            Text(
                text = emergency.titleKn,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                color = Color.Black
            )
        }
    }
}

fun getEmergencyIcon(id: String): ImageVector {
    return when(id) {
        "snake_bite" -> Icons.Default.Pets
        "choking" -> Icons.Default.Face
        "burn" -> Icons.Default.LocalFireDepartment
        "heart_attack" -> Icons.Default.Favorite
        "fracture" -> Icons.Default.MedicalServices
        "electric_shock" -> Icons.Default.FlashOn
        "bleeding" -> Icons.Default.HealthAndSafety
        "fever" -> Icons.Default.Thermostat
        "heat_stroke" -> Icons.Default.Thermostat
        "poisoning" -> Icons.Default.Warning
        "dog_bite" -> Icons.Default.Pets
        "bee_sting" -> Icons.Default.PestControl
        "eye_injury" -> Icons.Default.Visibility
        "nose_bleed" -> Icons.Default.Face
        "sprain" -> Icons.Default.MedicalServices
        "fainting" -> Icons.Default.Sick
        "seizure" -> Icons.Default.Warning
        "drowning" -> Icons.Default.Water
        "head_injury" -> Icons.Default.HealthAndSafety
        "diabetic_emergency" -> Icons.Default.MedicalServices
        "asthma_attack" -> Icons.Default.Face
        else -> Icons.Default.Info
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(emergencyId: String, navController: NavController) {
    val emergency = remember { EmergencyRepository.getEmergencies().find { it.id == emergencyId } }
    val context = LocalContext.current
    val ttsManager = remember { TTSManager(context) }
    
    DisposableEffect(Unit) {
        onDispose { ttsManager.shutdown() }
    }

    if (emergency == null) {
        Text("Emergency not found")
        return
    }

    val pagerState = rememberPagerState(pageCount = { emergency.steps.size })

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(emergency.titleEn, color = White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.Info, contentDescription = "Back", tint = White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = EmergencyRed)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            // Progress Indicator
            LinearProgressIndicator(
                progress = { (pagerState.currentPage + 1).toFloat() / emergency.steps.size },
                modifier = Modifier.fillMaxWidth().height(8.dp),
                color = SafetyGreen,
                trackColor = SafetyGreen.copy(alpha = 0.2f)
            )

            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) { page ->
                val step = emergency.steps[page]
                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Top
                ) {
                    Surface(
                        color = EmergencyRedContainer,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.size(120.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    imageVector = getEmergencyIcon(emergencyId),
                                    contentDescription = null,
                                    modifier = Modifier.size(64.dp),
                                    tint = EmergencyRed
                                )
                                Text(
                                    text = "Step ${page + 1}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = EmergencyRed
                                )
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(32.dp))
                    
                    Text(
                        text = step.instructionEn,
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                        textAlign = TextAlign.Center,
                        lineHeight = 32.sp
                    )
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    Text(
                        text = step.instructionKn,
                        style = MaterialTheme.typography.titleLarge,
                        textAlign = TextAlign.Center,
                        color = EmergencyRed,
                        lineHeight = 30.sp
                    )
                    
                    if (step.isCaution) {
                        Spacer(modifier = Modifier.height(32.dp))
                        Surface(
                            color = Color(0xFFFFEBEE),
                            shape = RoundedCornerShape(12.dp),
                            border = androidx.compose.foundation.BorderStroke(2.dp, Color.Red)
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.Warning, contentDescription = null, tint = Color.Red)
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = "DANGER / CAUTION",
                                    color = Color.Red,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp
                                )
                            }
                        }
                    }
                }
            }

            // Audio Controls
            Surface(
                tonalElevation = 8.dp,
                shadowElevation = 8.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Button(
                        onClick = { 
                            val step = emergency.steps[pagerState.currentPage]
                            ttsManager.speak(step.instructionKn)
                        },
                        modifier = Modifier.weight(1f).height(64.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SafetyGreen),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.PlayArrow, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("ಕೇಳಿ (Listen)", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HospitalFinderScreen(navController: NavController) {
    val hospitals = remember { EmergencyRepository.getSimulatedHospitals() }
    val context = LocalContext.current
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nearby Emergency Centers", color = White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.Info, contentDescription = "Back", tint = White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = EmergencyRed)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(hospitals) { hospital ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(hospital.name, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
                                Text(hospital.address, style = MaterialTheme.typography.bodyMedium)
                            }
                            Text(hospital.distance, fontWeight = FontWeight.Bold, color = SafetyGreen)
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = { /* Simulated Call */ },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = SafetyGreen)
                        ) {
                            Icon(Icons.Default.Call, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Call ${hospital.phone}")
                        }
                    }
                }
            }
        }
    }
}
