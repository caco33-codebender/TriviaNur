package com.caco.trivianur.data.repository

import com.caco.trivianur.data.model.Question
import com.caco.trivianur.data.network.QuestionAPI
import com.caco.trivianur.util.Resource
import javax.inject.Inject

class QuestionRepository @Inject constructor(
    private val questionAPI: QuestionAPI
) {
    suspend fun getAllImanibillahQuestions(): Resource<Question> {
        return try {
            if (questionAPI.getAllImanibillahQuestions().isSuccessful) {
                Resource.Success(questionAPI.getAllImanibillahQuestions().body())
            }else {
                Resource.Error("Network Response Error Failed!")
            }
        } catch (e: Exception) {
            Resource.Error("${e.message} ")
        }
    }

    suspend fun getAllMeleklerQuestions(): Resource<Question> {
        return try {
            if (questionAPI.getAllMeleklerQuestions().isSuccessful) {
                Resource.Success(questionAPI.getAllMeleklerQuestions().body())
            }else {
                Resource.Error("Network Response Error Failed!")
            }
        } catch (e: Exception) {
            Resource.Error("${e.message} ")
        }
    }

    suspend fun getAllKitaplarQuestions(): Resource<Question> {
        return try {
            if (questionAPI.getAllKitaplarQuestions().isSuccessful) {
                Resource.Success(questionAPI.getAllKitaplarQuestions().body())
            }else {
                Resource.Error("Network Response Error Failed!")
            }
        } catch (e: Exception) {
            Resource.Error("${e.message} ")
        }
    }

    suspend fun getAllPeygamberlerQuestions(): Resource<Question> {
        return try {
            if (questionAPI.getAllPeygamberlerQuestions().isSuccessful) {
                Resource.Success(questionAPI.getAllPeygamberlerQuestions().body())
            }else {
                Resource.Error("Network Response Error Failed!")
            }
        } catch (e: Exception) {
            Resource.Error("${e.message} ")
        }
    }

    suspend fun getAllAhiretgunuQuestions(): Resource<Question> {
        return try {
            if (questionAPI.getAllAhiretGunuQuestions().isSuccessful) {
                Resource.Success(questionAPI.getAllAhiretGunuQuestions().body())
            }else {
                Resource.Error("Network Response Error Failed!")
            }
        } catch (e: Exception) {
            Resource.Error("${e.message} ")
        }
    }

    suspend fun getAllKaderQuestions(): Resource<Question> {
        return try {
            if (questionAPI.getAllKaderQuestions().isSuccessful) {
                Resource.Success(questionAPI.getAllKaderQuestions().body())
            }else {
                Resource.Error("Network Response Error Failed!")
            }
        } catch (e: Exception) {
            Resource.Error("${e.message} ")
        }
    }
}
