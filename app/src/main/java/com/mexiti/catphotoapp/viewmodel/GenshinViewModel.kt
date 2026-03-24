package com.mexiti.catphotoapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mexiti.catphotoapp.model.GenshinModel
import com.mexiti.catphotoapp.network.GenshinApi
import com.mexiti.catphotoapp.ui.GenshinApp
import com.mexiti.catphotoapp.ui.screens.GenshinPhotoCard
import kotlinx.coroutines.launch
import java.io.IOException

sealed interface GenshinUiState{
    data class Success(val photos: List<GenshinModel>): GenshinUiState
    object Error: GenshinUiState
    object Loading: GenshinUiState
}

class GenshinViewModel: ViewModel(){
    var genshinUistate: GenshinUiState by mutableStateOf(GenshinUiState.Loading)
        private set

    init {
        getGenshinPhotos()
    }

    fun getGenshinPhotos(){
        viewModelScope.launch {
            genshinUistate = try {
                val listResult=GenshinApi.retrofitService.getPhotos()
                val tenModels = listResult.subList(30,40).mapIndexed { index, name ->
                    GenshinModel(
                        name = name,
                        id = index+30, // Le asignamos el índice como ID
                        vision = "",
                        weapon = ""
                    )
                }
                GenshinUiState.Success(tenModels)
            }
            catch (e: IOException){
                GenshinUiState.Error
            }


        }
    }
}