package com.example.marveltimeline.data.local

import androidx.room.TypeConverter
import com.example.marveltimeline.domain.model.InfinityGem
import com.example.marveltimeline.domain.model.Marathon
import com.example.marveltimeline.domain.model.MediaType
import com.example.marveltimeline.domain.model.Saga
import com.google.gson.reflect.TypeToken
import com.google.gson.Gson

class Converters {

    private val gson = Gson()

    // ===================== MediaType =====================
    @TypeConverter
    fun fromMediaType(mediaType: MediaType?): String? {
        return mediaType?.name
    }

    @TypeConverter
    fun toMediaType(value: String?): MediaType? {
        return value?.let { MediaType.valueOf(it) }
    }

    // ===================== Saga =====================
    @TypeConverter
    fun fromSaga(saga: Saga?): String? {
        return saga?.name
    }

    @TypeConverter
    fun toSaga(value: String?): Saga? {
        return value?.let { Saga.valueOf(it) }
    }

    // ===================== Marathon =====================
    @TypeConverter
    fun fromMarathon(marathon: Marathon?): String? {
        return marathon?.name
    }

    @TypeConverter
    fun toMarathon(value: String?): Marathon? {
        return value?.let { Marathon.valueOf(it) }
    }

    // ===================== InfinityGem List =====================
    @TypeConverter
    fun fromInfinityGemList(gems: List<InfinityGem>?): String? {
        return gems?.let { gson.toJson(it) }
    }

    @TypeConverter
    fun toInfinityGemList(json: String?): List<InfinityGem>? {
        return json?.let {
            gson.fromJson(
                it,
                object : TypeToken<List<InfinityGem>>() {}.type
            )
        }
    }

    // ===================== String List (si lo necesitas) =====================
    @TypeConverter
    fun fromStringList(list: List<String>?): String? {
        return list?.let { gson.toJson(it) }
    }

    @TypeConverter
    fun toStringList(json: String?): List<String>? {
        return json?.let {
            gson.fromJson(
                it,
                object : TypeToken<List<String>>() {}.type
            )
        }
    }
}