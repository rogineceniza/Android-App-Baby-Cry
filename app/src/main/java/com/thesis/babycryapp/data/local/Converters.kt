package com.thesis.babycryapp.data.local

import androidx.room.TypeConverter

class Converters {

    @TypeConverter
    fun fromCryType(value: CryType?): String? = value?.name

    @TypeConverter
    fun toCryType(value: String?): CryType? = value?.let { CryType.valueOf(it) }

    @TypeConverter
    fun fromUploadStatus(value: UploadStatus): String = value.name

    @TypeConverter
    fun toUploadStatus(value: String): UploadStatus = UploadStatus.valueOf(value)
}
