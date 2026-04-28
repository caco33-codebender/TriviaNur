package com.caco.trivianur.data.network

import com.caco.trivianur.data.model.Question
import retrofit2.Response
import retrofit2.http.GET
import javax.inject.Singleton

//Bu API üzerinden gerekli çağırma işlemlerini yapacağız..
//Sadece çağırmakta kullandığımızdan interface çevirdik, içeriği başka bir
// katman üzerinden tamamladığımızdan dolayı..
@Singleton //tek bir yerden erişim sağladığımız için singleton kullandık..
interface QuestionAPI {
    @GET("imanibillah.json")
    suspend fun getAllImanibillahQuestions(): Response<Question>

    @GET("melekler.json")
    suspend fun getAllMeleklerQuestions(): Response<Question>

    @GET("kitaplar.json")
    suspend fun getAllKitaplarQuestions(): Response<Question>

    @GET("peygamberler.json")
    suspend fun getAllPeygamberlerQuestions(): Response<Question>

    @GET("ahiretgunu.json")
    suspend fun getAllAhiretGunuQuestions(): Response<Question>

    @GET("kader.json")
    suspend fun getAllKaderQuestions(): Response<Question>
}
