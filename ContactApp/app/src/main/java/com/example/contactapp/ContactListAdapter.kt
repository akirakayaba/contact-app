package com.example.contactapp

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ContactListAdapter (private val contactList : List<Contact>) : RecyclerView.Adapter<ContactListAdapter.ContactViewHolder>(){

    class ContactViewHolder(itemView : View) : RecyclerView.ViewHolder(itemView){
        val profilePicture : ImageView = itemView.findViewById<ImageView>(R.id.profilePicture)
        val contactName : TextView = itemView.findViewById<TextView>(R.id.nameTextView)
        val contactType : TextView = itemView.findViewById<TextView>(R.id.contactTextView)
        val profileLabel : TextView = itemView.findViewById<TextView>(R.id.profileLabel)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.contact_view, parent, false)
        return ContactViewHolder(view)
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        val contact = contactList[position]
        if(contact.type == TYPE.EMAIL) {
            holder.profilePicture.setImageResource(R.drawable.ic_gmail)
            holder.profileLabel.text = "Tap to Email"
        }
        else{
            holder.profilePicture.setImageResource(R.drawable.ic_phone)
            holder.profileLabel.text = "Tap to Call"
        }

        holder.contactName.text = "Name     ${contact.name}"
        holder.contactType.text = "Details     ${contact.contact}"

        holder.itemView.setOnClickListener{
                val context = holder.itemView.context
            if(contact.type == TYPE.EMAIL){
                val intent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:${contact.contact}")
                }
                context.startActivity(intent)
            }
            else if(contact.type == TYPE.PHONE){
                val intent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:${contact.contact}")
                }
                context.startActivity(intent)
            }
        }
    }
    override fun getItemCount(): Int = contactList.size
}