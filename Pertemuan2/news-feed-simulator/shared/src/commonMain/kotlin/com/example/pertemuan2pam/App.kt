package com.example.pertemuan2pam

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlin.random.Random

data class News(val id: Int, val title: String, val category: String)

@Composable
fun App() {
    MaterialTheme {

        val _readCount = remember { MutableStateFlow(0) }
        val readCount by _readCount.collectAsState()

        var rawNewsList by remember { mutableStateOf(listOf<News>()) }
        var loadingDetailId by remember { mutableStateOf<Int?>(null) }


        val categories = listOf("All", "Tech", "Sports", "Politics", "Gaming")
        var selectedTabIndex by remember { mutableStateOf(0) }

        val scope = rememberCoroutineScope()


        LaunchedEffect(Unit) {
            val newsFlow = flow {
                val catList = listOf("Tech", "Sports", "Politics", "Gaming")
                for (i in 1..20) {
                    delay(2000) // Delay 2 detik sesuai syarat tugas
                    emit(News(id = i, title = "Berita Terkini $i", category = catList.random()))
                }
            }

            newsFlow

                .catch {
                    emit(News(id = -1, title = "Gagal memuat berita", category = "Tech"))
                }
                .collect { newNews ->
                    rawNewsList = listOf(newNews) + rawNewsList
                }
        }


        val filteredNews = rawNewsList.filter { news ->
            if (selectedTabIndex == 0) true
            else news.category.equals(categories[selectedTabIndex], ignoreCase = true)
        }.map { news ->
            "[${news.category.uppercase()}] - ${news.title}"
        }

        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

            Card(modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)) {
                Text(
                    text = "📊 Total Berita Dibaca: $readCount",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(16.dp)
                )
            }


            ScrollableTabRow(
                selectedTabIndex = selectedTabIndex,
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
            ) {
                categories.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index },
                        text = { Text(text = title) }
                    )
                }
            }

            Text("Feed Berita (Muncul tiap 2 detik):", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))


            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(filteredNews) { newsItem ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Row(
                            modifier = Modifier.padding(16.dp).fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = newsItem, modifier = Modifier.weight(1f))

                            Button(
                                onClick = {

                                    scope.launch(Dispatchers.Default) {
                                        loadingDetailId = newsItem.hashCode()
                                        delay(1000)
                                        _readCount.value++
                                        loadingDetailId = null
                                    }
                                },
                                enabled = loadingDetailId != newsItem.hashCode()
                            ) {
                                Text(if (loadingDetailId == newsItem.hashCode()) "Loading..." else "Baca")
                            }
                        }
                    }
                }
            }
        }
    }
}