package com.example.test.data

import java.io.Serializable

data class Person(
    val firstName: String,
    val lastName: String,
    val city: String,
    val country: String,
    val age: Int
): Serializable
