package com.example.roobdbmvvmjob2.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.roobdbmvvmjob2.model.UserProfile
import com.example.roobdbmvvmjob2.databinding.ActivityProfileDetailsBinding

class ProfileDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileDetailsBinding
    private lateinit var userProfile: UserProfile

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        userProfile = intent.getSerializableExtra("USER_PROFILE") as UserProfile

        populateFields()
    }

    private fun populateFields() {
        binding.nameTextView.text = userProfile.name
        binding.emailTextView.text = userProfile.email
        binding.dobTextView.text = userProfile.dob
        binding.districtTextView.text = userProfile.district
        binding.mobileTextView.text = userProfile.mobile
    }
}