package com.example.componentesexploration

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ComponentExplorationApp()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentExplorationApp() {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Contenedores", "Controles 1", "Controles 2")

    Column {
        // TopAppBar
        TopAppBar(
            title = { Text("Exploración de Componentes") },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        )

        // TabRow para navegación
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        // Contenido según tab seleccionado
        when (selectedTab) {
            0 -> ContenedoresDemo()
            1 -> ControlesDemo1()
            2 -> ControlesDemo2()
        }
    }
}

// CONTENEDORES
@Composable
fun ContenedoresDemo() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(16.dp)
    ) {
        item {
            Text("CONTENEDORES", fontSize = 20.sp, color = Color.Blue)
            Spacer(modifier = Modifier.height(8.dp))
        }

        // LazyColumn Demo
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("LazyColumn", fontSize = 16.sp)
                    Text("Lista vertical con scroll eficiente", fontSize = 12.sp, color = Color.Gray)
                }
            }
        }

        // LazyRow Demo
        item {
            Text("LazyRow - Lista horizontal:")
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(horizontal = 16.dp)
            ) {
                items(5) { index ->
                    Card(
                        modifier = Modifier.size(80.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.Cyan.copy(alpha = 0.3f))
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Text("$index")
                        }
                    }
                }
            }
        }

        // Grid Demo
        item {
            Text("LazyVerticalGrid - Cuadrícula:")
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier.height(200.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(9) { index ->
                    Surface(
                        modifier = Modifier
                            .aspectRatio(1f)
                            .background(Color.Green.copy(alpha = 0.3f)),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("G$index")
                        }
                    }
                }
            }
        }

        // ConstraintLayout (simulado con Box)
        item {
            Text("ConstraintLayout (simulado):")
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(Color.Yellow.copy(alpha = 0.2f))
            ) {
                Text("Esquina Superior", modifier = Modifier.align(Alignment.TopStart))
                Text("Centro", modifier = Modifier.align(Alignment.Center))
                Text("Esquina Inferior", modifier = Modifier.align(Alignment.BottomEnd))
            }
        }

        // Scaffold Demo
        item {
            Text("Scaffold:")
            Text("Estructura principal de la app (TopBar + contenido)", fontSize = 12.sp, color = Color.Gray)
        }

        // Surface Demo
        item {
            Surface(
                modifier = Modifier.fillMaxWidth().height(60.dp),
                color = Color.Magenta.copy(alpha = 0.3f),
                shape = RoundedCornerShape(12.dp),
                shadowElevation = 4.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("Surface - Superficie con elevación")
                }
            }
        }
    }
}

// CONTROLES GRUPO 1
@Composable
fun ControlesDemo1() {
    var showDialog by remember { mutableStateOf(false) }
    var checkedState by remember { mutableStateOf(false) }
    var sliderValue by remember { mutableFloatStateOf(0.5f) }
    var switchState by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(16.dp)
    ) {
        item {
            Text("CONTROLES - GRUPO 1", fontSize = 20.sp, color = Color.Blue)
        }

        // AlertDialog
        item {
            Button(onClick = { showDialog = true }) {
                Text("Mostrar AlertDialog")
            }
            if (showDialog) {
                AlertDialog(
                    onDismissRequest = { showDialog = false },
                    title = { Text("AlertDialog") },
                    text = { Text("Este es un diálogo de alerta demo") },
                    confirmButton = {
                        TextButton(onClick = { showDialog = false }) {
                            Text("OK")
                        }
                    }
                )
            }
        }

        // Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Blue.copy(alpha = 0.1f))
            ) {
                Text(
                    "Card - Tarjeta con elevación",
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        // Checkbox
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = checkedState,
                    onCheckedChange = { checkedState = it }
                )
                Text("Checkbox - Estado: ${if (checkedState) "Marcado" else "Desmarcado"}")
            }
        }

        // FloatingActionButton
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                FloatingActionButton(
                    onClick = { /* Acción FAB */ }
                ) {
                    Icon(Icons.Default.Add, contentDescription = "FAB")
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text("FloatingActionButton")
            }
        }

        // Icon
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.Favorite,
                    contentDescription = "Icono",
                    tint = Color.Red,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Icon - Icono vectorial")
            }
        }

        // Image (placeholder)
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Simulación de Image con Box
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .background(Color.Gray.copy(alpha = 0.3f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("IMG")
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text("Image - Componente de imagen")
            }
        }

        // ProgressBar (CircularProgressIndicator)
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                CircularProgressIndicator(modifier = Modifier.size(32.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("ProgressBar - Indicador de progreso")
            }
        }

        // RadioButton
        item {
            val options = listOf("Opción 1", "Opción 2", "Opción 3")
            var selectedOption by remember { mutableStateOf(options[0]) }

            Text("RadioButton:")
            options.forEach { option ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selectedOption == option,
                        onClick = { selectedOption = option }
                    )
                    Text(option)
                }
            }
        }

        // Slider
        item {
            Text("Slider - Valor: ${(sliderValue * 100).toInt()}%")
            Slider(
                value = sliderValue,
                onValueChange = { sliderValue = it },
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Spacer
        item {
            Text("Spacer - Espacio entre elementos:")
            Row {
                Text("Texto 1")
                Spacer(modifier = Modifier.width(50.dp))
                Text("Texto 2")
            }
        }

        // Switch
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Switch(
                    checked = switchState,
                    onCheckedChange = { switchState = it }
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Switch - Estado: ${if (switchState) "Encendido" else "Apagado"}")
            }
        }
    }
}

// CONTROLES GRUPO 2
@Composable
fun ControlesDemo2() {
    var showBottomSheet by remember { mutableStateOf(false) }
    var showSnackbar by remember { mutableStateOf(false) }
    var selectedPage by remember { mutableStateOf(0) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(16.dp)
    ) {
        item {
            Text("CONTROLES - GRUPO 2", fontSize = 20.sp, color = Color.Blue)
        }

        // BottomNavigation (simulado)
        item {
            Text("BottomNavigation:")
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Blue.copy(alpha = 0.1f))
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                listOf("Home", "Search", "Profile").forEach { item ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Home, contentDescription = null, modifier = Modifier.size(20.dp))
                        Text(item, fontSize = 10.sp)
                    }
                }
            }
        }

        // Dialog (similar a AlertDialog)
        item {
            Button(onClick = { showBottomSheet = true }) {
                Text("Mostrar Dialog Info")
            }
            if (showBottomSheet) {
                AlertDialog(
                    onDismissRequest = { showBottomSheet = false },
                    title = { Text("Dialog") },
                    text = { Text("Componente de diálogo genérico") },
                    confirmButton = {
                        TextButton(onClick = { showBottomSheet = false }) {
                            Text("Cerrar")
                        }
                    }
                )
            }
        }

        // Divider
        item {
            Text("Divider - Línea divisoria:")
            Divider(
                modifier = Modifier.fillMaxWidth(),
                thickness = 2.dp,
                color = Color.Gray
            )
        }

        // DropDownMenu (simulado)
        item {
            var expanded by remember { mutableStateOf(false) }
            var selectedText by remember { mutableStateOf("Seleccionar opción") }

            Box {
                Button(onClick = { expanded = true }) {
                    Text("DropDownMenu: $selectedText")
                }
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    listOf("Opción A", "Opción B", "Opción C").forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                selectedText = option
                                expanded = false
                            }
                        )
                    }
                }
            }
        }

        // LazyVerticalGrid (ya mostrado antes)
        item {
            Text("LazyVerticalGrid - (Ver en Contenedores)")
        }

        // NavigationRail (simulado)
        item {
            Text("NavigationRail:")
            Row {
                Column(
                    modifier = Modifier
                        .width(80.dp)
                        .height(200.dp)
                        .background(Color.Green.copy(alpha = 0.1f)),
                    verticalArrangement = Arrangement.SpaceEvenly,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    repeat(3) {
                        Icon(Icons.Default.Star, contentDescription = null)
                    }
                }
                Text(
                    "Barra de navegación lateral",
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        // OutlinedTextField
        item {
            var textValue by remember { mutableStateOf("") }
            OutlinedTextField(
                value = textValue,
                onValueChange = { textValue = it },
                label = { Text("OutlinedTextField") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Pager (simulado con TabRow)
        item {
            Text("Pager (simulado):")
            TabRow(selectedTabIndex = selectedPage) {
                repeat(3) { index ->
                    Tab(
                        selected = selectedPage == index,
                        onClick = { selectedPage = index },
                        text = { Text("Página ${index + 1}") }
                    )
                }
            }
        }

        // Snackbar
        item {
            Button(onClick = { showSnackbar = true }) {
                Text("Mostrar Snackbar")
            }
            if (showSnackbar) {
                LaunchedEffect(showSnackbar) {
                    kotlinx.coroutines.delay(2000)
                    showSnackbar = false
                }
            }
        }

        // TabRow (ya usado arriba)
        item {
            Text("TabRow - (Ver navegación superior)")
        }

        // Tooltip (simulado)
        item {
            Text("Tooltip - Información contextual:")
            Button(onClick = {}) {
                Text("Hover para tooltip (simulado)")
            }
            Text("💡 Información adicional", fontSize = 10.sp, color = Color.Gray)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewComponentExploration() {
    MaterialTheme {
        ComponentExplorationApp()
    }
}