package com.vitorviana.todolist.ui.feature.addedit

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.vitorviana.todolist.data.TodoRepository
import com.vitorviana.todolist.ui.UiEvent
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class AddEditViewModel (
    private val id: Long? = null,
    private val repository: TodoRepository,
): ViewModel(){

    var title by mutableStateOf("")
        private set

    var description by mutableStateOf<String?>(null)
        private set

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    init{
        id?.let{
            viewModelScope.launch {
                val todo = repository.getById(id)
                title = todo?.title ?: ""
                description = todo?.description
            }
        }
    }


    fun onEvent(event: AddEditEvent){

        when(event){
            is AddEditEvent.TitleChanged -> {
                title = event.title
            }
            is AddEditEvent.DescriptionChanged -> {
                description = event.description
            }
            AddEditEvent.Save -> {
                saveTodo()
            }
        }

    }

    // acionando coroutines
    private fun saveTodo(){
        viewModelScope.launch {

            if(title.isBlank()){
                _uiEvent.send(UiEvent.ShowSnackbar("Title cannot be empty"))
                return@launch
            }

            repository.insert(title = title, description = description, id = id)
            _uiEvent.send(UiEvent.NavigateBack)
        }
    }
}