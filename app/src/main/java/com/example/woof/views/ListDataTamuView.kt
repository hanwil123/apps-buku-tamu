@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.woof.views

import com.example.woof.model.DataBukuTamu
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun DataListTamuView(
    navController: NavController,
    list: SnapshotStateList<DataBukuTamu>
) {
    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = { Text("List Tamu") }
            )
        },
        bottomBar = {
            Button(onClick = { navController.navigate("ApiList") }) {
                Text("List Api View")
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("AddOrang") }) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Tamu")
            }
        }
    ) { innerPadding ->
        LazyColumn(Modifier.padding(innerPadding)) {
            items(list) { tamu ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "Nama: ${tamu.nama}", style = MaterialTheme.typography.titleMedium)
                        Text(text = "HP: ${tamu.nomerHp}")
                        Text(text = "Alamat: ${tamu.alamat}")
                    }
                }
            }
        }
    }
}
