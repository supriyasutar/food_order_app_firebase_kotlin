package com.example.foodorderapp.domain

import com.google.firebase.database.PropertyName

data class Category (

    @get:PropertyName("Id")
    @set:PropertyName("Id")
    var id: Int = 0,

    @get:PropertyName("ImagePath")
    @set:PropertyName("ImagePath")
    var imagePath: String? = null,

    @get:PropertyName("Name")
    @set:PropertyName("Name")
    var name: String? = null
)
