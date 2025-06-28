package com.example.contactapp.fragments


import android.os.Bundle
import android.util.Log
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

class PhoneFragment : Fragment(){

    private val sharedViewModel :SharedViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        return inflater.inflate(R.layout.fragment_phone, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {


        val submitButton = view.findViewById<MaterialButton>(R.id.phone_submit_button)

        submitButton.setOnClickListener{
            val contactName = view.findViewById<EditText>(R.id.phone_contact_name).text.toString()
            val contactDetails = view.findViewById<EditText>(R.id.phone_contact_number).text.toString()

            if(contactDetails.isNotEmpty()){
                val contact = Contact(contactName,  contactDetails, TYPE.PHONE)
                sharedViewModel.addContact(contact)
                Toast.makeText(requireContext(), "Phone Number Saved", Toast.LENGTH_SHORT).show()
            }else{
                Toast.makeText(requireContext(), "Enter a Phone Number", Toast.LENGTH_SHORT).show()
            }

        }
    }
}