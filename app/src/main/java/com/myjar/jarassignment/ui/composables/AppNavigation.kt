package com.myjar.jarassignment.ui.composables

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.myjar.jarassignment.data.model.ComputerItem
import com.myjar.jarassignment.ui.vm.JarViewModel

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    viewModel: JarViewModel,
) {
    val navController = rememberNavController()
    val navigate = remember { mutableStateOf<String>("") }

    NavHost(modifier = modifier, navController = navController, startDestination = "item_list") {
        composable("item_list") {
            ItemListScreen(
                viewModel = viewModel,
                onNavigateToDetail = { selectedItem -> navigate.value = selectedItem },
                navigate = navigate,
                navController = navController
            )
        }
        composable("item_detail/{itemId}") { backStackEntry ->
            val itemId = backStackEntry.arguments?.getString("itemId")
            ItemDetailScreen(itemId = itemId)
        }
    }
}

@Composable
fun ItemListScreen(
    viewModel: JarViewModel,
    onNavigateToDetail: (String) -> Unit,
    navigate: MutableState<String>,
    navController: NavHostController,
) {

    var searchQuery by remember { mutableStateOf("") }

    val items by viewModel.listStringData.collectAsState()

    val filteredItems = if (searchQuery.isBlank()) {
        items
    } else {
        items.filter { it.name.contains(searchQuery, ignoreCase = true) }
    }

    if (navigate.value.isNotBlank()) {
        val currRoute = navController.currentDestination?.route.orEmpty()
        if (!currRoute.contains("item_detail")) {
            navController.navigate("item_detail/${navigate.value}")
        }
        navigate.value = ""
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            SearchBar(
                query = searchQuery,
                onQueryChange = {
                    searchQuery = it

                },
            )
        }

        items(filteredItems) { item ->
            ItemCard(
                item = item,
                onClick = { onNavigateToDetail(item.id) }
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun ItemCard(item: ComputerItem, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() }
    ) {
        Text(text = item.name, fontWeight = FontWeight.Bold, color = Color.Black)
        item.data?.color?.let {
            Text(text = "Color : $it", fontWeight = FontWeight.Normal, color = Color.Black)
        }
        item.data?.capacity?.let {
            Text(text = "Capacity : $it", fontWeight = FontWeight.Normal, color = Color.Black)
        }
        item.data?.price?.let {
            Text(text = "Price : $$it", fontWeight = FontWeight.Normal, color = Color.Black)
        }
        item.data?.capacityGB?.let {
            Text(text = "Capacity GB : $it", fontWeight = FontWeight.Normal, color = Color.Black)
        }
        item.data?.screenSize?.let {
            Text(text = "Screen Size : $it", fontWeight = FontWeight.Normal, color = Color.Black)
        }
        item.data?.description?.let {
            Text(text = "Description : $it", fontWeight = FontWeight.Normal, color = Color.Black)
        }
        item.data?.generation?.let {
            Text(text = "Generation : $it", fontWeight = FontWeight.Normal, color = Color.Black)
        }
        item.data?.strapColour?.let {
            Text(text = "Strap Colour : $it", fontWeight = FontWeight.Normal, color = Color.Black)
        }
        item.data?.caseSize?.let {
            Text(text = "Case Size : $it", fontWeight = FontWeight.Normal, color = Color.Black)
        }
        item.data?.cpuModel?.let {
            Text(text = "CPU Model : $it", fontWeight = FontWeight.Normal, color = Color.Black)
        }
        item.data?.hardDiskSize?.let {
            Text(text = "Hard Disk Size : $it", fontWeight = FontWeight.Normal, color = Color.Black)
        }
    }
}

@Composable
fun ItemDetailScreen(itemId: String?) {
    // Fetch the item details based on the itemId
    // Here, you can fetch it from the ViewModel or repository
    Text(
        text = "Item Details for ID: $itemId",
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        placeholder = { Text("Search...") },
        singleLine = true,
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search Icon"
            )
        },
        colors = TextFieldDefaults.outlinedTextFieldColors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = Color.Gray
        )
    )
}
