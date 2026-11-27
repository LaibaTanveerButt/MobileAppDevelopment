package com.tradeeasy.utils


object ValidationUtils {

    fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()
    }

    fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }

    fun isValidName(name: String): Boolean {
        return name.trim().length >= 2
    }

    fun isNotEmpty(text: String): Boolean {
        return text.trim().isNotEmpty()
    }

    // Returns error message string or null if valid
    fun validateEmail(email: String): String? {
        return when {
            email.isEmpty() -> "Email is required"
            !isValidEmail(email) -> "Enter a valid email address"
            else -> null
        }
    }

    fun validatePassword(password: String): String? {
        return when {
            password.isEmpty() -> "Password is required"
            password.length < 6 -> "Password must be at least 6 characters"
            else -> null
        }
    }

    fun validateName(name: String): String? {
        return when {
            name.isEmpty() -> "Name is required"
            name.length < 2 -> "Name must be at least 2 characters"
            else -> null
        }
    }

    fun validateTitle(title: String): String? {
        return when {
            title.isEmpty() -> "Title is required"
            title.length < 3 -> "Title must be at least 3 characters"
            else -> null
        }
    }

    fun validateDescription(desc: String): String? {
        return when {
            desc.isEmpty() -> "Description is required"
            desc.length < 10 -> "Description must be at least 10 characters"
            else -> null
        }
    }
}