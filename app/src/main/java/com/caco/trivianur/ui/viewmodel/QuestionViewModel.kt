package com.caco.trivianur.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.caco.trivianur.data.model.Question
import com.caco.trivianur.data.repository.QuestionRepository
import com.caco.trivianur.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuestionViewModel @Inject constructor(
    private val questionRepository : QuestionRepository
): ViewModel() {
    //viewmodel ilk çalıştırıldığında verileri hiç almadığı
    //varsayımndan loading ile başlamamız uygundur..
    val questionState = mutableStateOf<Resource<Question>>(Resource.Loading())

    fun getAllQuestions(selectedCategory: String){
        questionState.value = Resource.Loading()
        viewModelScope.launch(Dispatchers.IO) {
            questionState.value = when (selectedCategory) {
                QuestionCategories.IMANIBILLAH.name -> questionRepository.getAllImanibillahQuestions()
                QuestionCategories.MELEKLER.name -> questionRepository.getAllMeleklerQuestions()
                QuestionCategories.KITAPLAR.name -> questionRepository.getAllKitaplarQuestions()
                QuestionCategories.PEYGAMBERLER.name -> questionRepository.getAllPeygamberlerQuestions()
                QuestionCategories.AHIRETGUNU.name -> questionRepository.getAllAhiretgunuQuestions()
                QuestionCategories.KADER.name -> questionRepository.getAllKaderQuestions()
                else -> {
                    Resource.Error(message = "Category not found")
                }
            }
        }
    }

    //Toplam soru sayısını, listenin uzunluğunu döndüren fonksiyon..
    fun getTotalQuestionsCount() : Int {
        return questionState.value.data?.toMutableList()?.size ?: 0

    }
}
