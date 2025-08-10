package com.example.roobdbmvvmjob2.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.roobdbmvvmjob2.model.UserProfile
import com.example.roobdbmvvmjob2.viewmodel.UserProfileViewModel
import com.example.roobdbmvvmjob2.databinding.ActivityAddProfileBinding

class AddProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddProfileBinding
    private lateinit var profileViewModel: UserProfileViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        profileViewModel = ViewModelProvider(this).get(UserProfileViewModel::class.java)

        binding.addBtn.setOnClickListener {
            val name = binding.profileNameEt.text.toString()
            val email = binding.profileEmailEt.text.toString()
            val dob = binding.profileDOBEt.text.toString()
            val district = binding.profileDistrictEt.text.toString()
            val mobile = binding.profileMobileEt.text.toString()

            val userProfile = UserProfile(
                name = name,
                email = email,
                dob = dob,
                district = district,
                mobile = mobile
            )
            profileViewModel.insertUserProfile(userProfile)

            finish()
        }
    }
}