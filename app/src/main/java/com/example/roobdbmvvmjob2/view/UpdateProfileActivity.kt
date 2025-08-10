package com.example.roobdbmvvmjob2.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.roobdbmvvmjob2.model.UserProfile
import com.example.roobdbmvvmjob2.viewmodel.UserProfileViewModel
import com.example.roobdbmvvmjob2.databinding.ActivityUpdateProfileBinding

class UpdateProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUpdateProfileBinding
    private lateinit var profileViewModel: UserProfileViewModel
    private lateinit var userProfile: UserProfile

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUpdateProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        profileViewModel = ViewModelProvider(this).get(UserProfileViewModel::class.java)
        userProfile = intent.getSerializableExtra("USER_PROFILE") as UserProfile

        populateFields()

        binding.updateBtn.setOnClickListener {
            updateUserProfile()
        }
    }

    private fun populateFields() {
        binding.profileNameEt.setText(userProfile.name)
        binding.profileEmailEt.setText(userProfile.email)
        binding.profileDOBEt.setText(userProfile.dob)
        binding.profileDistrictEt.setText(userProfile.district)
        binding.profileMobileEt.setText(userProfile.mobile)
    }

    private fun updateUserProfile() {
        val updatedUserProfile = UserProfile(
            id = userProfile.id,
            name = binding.profileNameEt.text.toString(),
            email = binding.profileEmailEt.text.toString(),
            dob = binding.profileDOBEt.text.toString(),
            district = binding.profileDistrictEt.text.toString(),
            mobile = binding.profileMobileEt.text.toString()
        )

        profileViewModel.updateUserProfile(updatedUserProfile)
        finish()
    }
}