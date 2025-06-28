package com.example.contactapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.contactapp.Contact
import android.app.Application
import android.content.Context
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken


class SharedViewModel(application: Application): AndroidViewModel(application) {
    val contactList  =  mutableListOf<Contact>()

    private val prefs = application.getSharedPreferences("my_contacts", Context.MODE_PRIVATE)
    private val key = "contacts_in_json"

    init {
        contactList.addAll(loadList())

    }

    private fun saveList(){
        val json = Gson().toJson(contactList)
        prefs.edit().putString(key, json).apply()
    }

    private fun loadList() : List<Contact>
    {
        val json = prefs.getString(key, null)

        if(json != null) {
            val type = object : TypeToken<List<Contact>>() {}.type
            return Gson().fromJson(json, type)
        }else{
            Log.d("loadList", "list didn't load list is null")
            return emptyList()
        }

    }

    fun addContact(contact: Contact){
        contactList.add(contact)
        saveList()
    }


}