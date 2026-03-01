/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example.woof

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.woof.ui.theme.WoofTheme
import com.example.woof.viewmodel.DataTamuRepository
import com.example.woof.views.AddNewDataTamuViews
import com.example.woof.views.DataListTamuView
import com.example.woof.views.GetApiListView

class MainActivity : ComponentActivity() {
    private val vm: DataTamuRepository by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WoofTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    MyApp(vm)
                }
            }
        }
    }
}

@Composable
fun MyApp(vm : DataTamuRepository){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "ListOrang" ) {
        composable("ListOrang") {
            DataListTamuView(navController, vm.stateList)
        }
        composable("AddOrang") {
            AddNewDataTamuViews(navController, vm)
        }
        composable("ApiList") {
            GetApiListView()
        }
    }
}
