package com.wasis002.myapplication

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Book(
    val id: String = "",
    var title: String = "",
    var author: String = "",
    var year: String = "",
    var description: String = "",
    var isCompleted: Boolean = false
) : Parcelable