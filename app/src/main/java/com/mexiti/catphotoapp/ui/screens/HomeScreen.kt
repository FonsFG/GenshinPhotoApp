package com.mexiti.catphotoapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import coil.request.ImageResult
import com.mexiti.catphotoapp.R
import com.mexiti.catphotoapp.model.GenshinModel
import com.mexiti.catphotoapp.viewmodel.GenshinUiState
import kotlin.coroutines.Continuation


@Composable

fun HomeScreen(
    genshinUiState: GenshinUiState,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
               ){
    when(genshinUiState){
        is GenshinUiState.Loading -> LoadingScreen(modifier.fillMaxSize())
        is GenshinUiState.Success -> PhotosGridScreen(genshinUiState.photos,modifier,contentPadding)
        is GenshinUiState.Error -> ErrorScreen(modifier.fillMaxSize())
    }

}

@Composable
fun PhotosGridScreen(
    photos:List<GenshinModel>,
    modifier: Modifier= Modifier,
    contentPadding: PaddingValues= PaddingValues(0.dp)
){
    LazyVerticalGrid(
        columns = GridCells.Adaptive(150.dp),
        modifier.padding(horizontal = 4.dp),
        contentPadding = contentPadding
    ) {
        items(
            items=photos,
            key={photo->photo.id}
       ){
         photo ->GenshinPhotoCard(photo=photo,
            modifier = modifier.padding(4.dp)
                .fillMaxWidth()
                .aspectRatio(1.5f))
        }
    }

}

@Composable
fun GenshinPhotoCard(photo: GenshinModel,modifier: Modifier){
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
    ) { }
    AsyncImage(
        model = ImageRequest.Builder(context = LocalContext.current)
            .data(photo.imageURL)
            .crossfade(true)
            .build()
        ,
        contentDescription = stringResource(R.string.genshin_image),
        modifier = modifier,
        error = painterResource(id=R.drawable.error_404),
        placeholder = painterResource(id=R.drawable.carga),
        contentScale = ContentScale.Fit
    )
}

@Composable
fun LoadingScreen(modifier: Modifier= Modifier){
    Box(modifier = modifier,
        contentAlignment = Alignment.Center){
        Image(painter= painterResource(id=R.drawable.loader),
            contentDescription = stringResource(R.string.loading)
        )
    }
}

@Composable
fun ErrorScreen(modifier: Modifier= Modifier){
    Box(modifier = modifier,
        contentAlignment = Alignment.Center){
        Image(painter = painterResource(id=R.drawable.error_load),
            contentDescription = stringResource(R.string.error)
        )
    }
}

@Composable
fun ResultScreen(photos:String, modifier: Modifier = Modifier){
    Box(modifier = modifier,
        contentAlignment = Alignment.Center
        ){
        Text(text = photos )
    }
}
/*
@Preview
@Composable
fun HomeScreenPreview(){
    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        HomeScreen(stringResource(R.string.placeholder_result))
    }

}
*/