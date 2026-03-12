package com.example.facefit.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.facefit.data.Resource
import com.example.facefit.data.repository.AuthRepository
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: AuthRepository) : ViewModel() {

    private val _authState = MutableLiveData<Resource<FirebaseUser>>()
    val authState: LiveData<Resource<FirebaseUser>> = _authState

    fun login(email: String, password: String) {
        if (email.isEmpty() || password.isEmpty()) {
            _authState.value = Resource.Error("Email and password cannot be empty")
            return
        }
        viewModelScope.launch {
            _authState.value = Resource.Loading
            _authState.value = repository.login(email, password)
        }
    }

    fun signup(email: String, password: String) {
        if (email.isEmpty() || password.isEmpty()) {
            _authState.value = Resource.Error("Email and password cannot be empty")
            return
        }
        viewModelScope.launch {
            _authState.value = Resource.Loading
            _authState.value = repository.signup(email, password)
        }
    }

    fun getCurrentUser() = repository.getCurrentUser()
}