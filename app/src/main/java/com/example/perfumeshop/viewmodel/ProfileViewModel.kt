package com.example.perfumeshop.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.perfumeshop.data.Profile
import com.example.perfumeshop.data.ProfileRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val repository: ProfileRepository
) : ViewModel() {

    val profile: StateFlow<Profile> = repository.profile
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = Profile()
        )

    fun saveProfile(name: String, email: String) {
        viewModelScope.launch { repository.save(name, email) }
    }

    fun resetProfile() {
        viewModelScope.launch { repository.clear() }
    }

    companion object {
        fun factory(repository: ProfileRepository) = viewModelFactory {
            initializer { ProfileViewModel(repository) }
        }
    }
}