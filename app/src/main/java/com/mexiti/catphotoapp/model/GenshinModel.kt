package com.mexiti.catphotoapp.model

import kotlinx.serialization.Serializable

@Serializable
data class GenshinModel(
    val name : String,
    val id: Int,
    val vision : String,
    val weapon:String,
){val imageURL: String
    get()="https://genshin.jmp.blue/characters/${name.lowercase()}/gacha-splash"}
