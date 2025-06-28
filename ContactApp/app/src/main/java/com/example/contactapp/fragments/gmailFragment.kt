package com.example.contactapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.contactapp.Contact
import com.example.contactapp.R
import com.example.contactapp.TYPE
import com.example.contactapp.viewmodel.SharedViewModel
import com.google.android.material.button.MaterialButton

class GmailFragment : Fragment() {
    private val sharedViewModel : SharedViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragent_gmail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val submitButton = view.findViewById<MaterialButton>(R.id.email_contact_submit)

        submitButton.setOnClickListener{
            val contactName = view.findViewById<EditText>(R.id.email_contact_name).text.toString()
            val contactEmail = view.findViewById<EditText>(R.id.email_contact_address).text.toString()

            if(contactEmail.isNotEmpty()){
                val contact  = Contact(contactName, contactEmail, TYPE.EMAIL)
                sharedViewModel.addContact(contact)
                Toast.makeText(requireContext(), "Email saved", Toast.LENGTH_SHORT).show()
            }else{
                Toast.makeText(requireContext(), "Enter a email address", Toast.LENGTH_SHORT).show()

            }
        }
    }
}