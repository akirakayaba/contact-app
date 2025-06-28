package com.example.contactapp

enum class TYPE {
    EMAIL,
    PHONE
}

data class Contact(val name: String, val contact : String, val type : TYPE)