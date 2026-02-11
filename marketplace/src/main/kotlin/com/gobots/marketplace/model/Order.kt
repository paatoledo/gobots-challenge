package com.gobots.marketplace.model

data class Order (

    val id: String,
    val storeId: String,
    var status: String
)