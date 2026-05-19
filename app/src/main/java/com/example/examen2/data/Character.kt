package com.example.examen2.data

import com.google.gson.annotations.SerializedName

data class Character(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("image") val image: String? = null,
    @SerializedName("gender") val gender: String? = null,
    @SerializedName("hairColor") val hairColor: String? = null,
    @SerializedName("occupation") val occupation: String? = null,
    @SerializedName("firstEpisode") val firstEpisode: String? = null,
    @SerializedName("voicedBy") val voicedBy: String? = null,
    @SerializedName("url") val url: String? = null
)
