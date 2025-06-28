package com.example.contactapp
//format contact_view layout
//recycle view
//onclick opens viewholder with the enum
//data persistens gson and sharedpersistense
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.example.contactapp.fragments.PhoneFragment
import com.example.contactapp.fragments.ContactListFragment
import com.example.contactapp.fragments.GmailFragment
import com.example.contactapp.viewmodel.SharedViewModel

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)




        loadFragment(ContactListFragment())

        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigation.setOnItemSelectedListener{
            when(it.itemId){
                R.id.nav_gmail -> loadFragment(GmailFragment())
                R.id.nav_phone -> loadFragment(PhoneFragment())
                R.id.nav_contact_list -> loadFragment(ContactListFragment())
            }
            true
        }

    }

    private fun loadFragment(fragment: Fragment){
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment).commit()
    }

}