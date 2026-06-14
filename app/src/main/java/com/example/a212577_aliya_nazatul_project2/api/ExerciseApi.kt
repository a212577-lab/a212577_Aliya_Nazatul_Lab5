package com.example.a212577_aliya_nazatul_project2.api

import retrofit2.http.GET
import retrofit2.http.Headers

interface ExerciseApi {

    @Headers(
        "X-RapidAPI-Key: 65cb75efa9msha56c0ac92ce02d0p102303jsnb5b89776d0bc",
        "X-RapidAPI-Host: exercisedb.p.rapidapi.com"
    )
    @GET("exercises?limit=20")
    suspend fun getExercises(): List<Exercise>
}