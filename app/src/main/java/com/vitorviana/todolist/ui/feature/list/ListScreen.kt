package com.vitorviana.todolist.ui.feature.list

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.vitorviana.todolist.data.TodoDatabaseProvider
import com.vitorviana.todolist.data.TodoRepositoryimpl
import com.vitorviana.todolist.domain.Todo
import com.vitorviana.todolist.domain.todo1
import com.vitorviana.todolist.domain.todo2
import com.vitorviana.todolist.domain.todo3
import com.vitorviana.todolist.navigation.AddEditRoute
import com.vitorviana.todolist.ui.UiEvent
import com.vitorviana.todolist.ui.components.TodoItem
import com.vitorviana.todolist.ui.theme.TodoListTheme

@Composable
fun ListScreen(

    navigateToAddEditScreen: (id: Long?) -> Unit

) {

    val context = LocalContext.current.applicationContext
    val database = TodoDatabaseProvider.provide(context)
    val repository = TodoRepositoryimpl(dao = database.todoDao)
    val viewModel = viewModel<ListViewModel>{
        ListViewModel(repository = repository)
    }

    val todos by viewModel.todos.collectAsState()


    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { uiEvent ->
            when(uiEvent){

                is UiEvent.Navigate <*> -> {
                    when(uiEvent.route){
                        is AddEditRoute -> {
                            navigateToAddEditScreen(uiEvent.route.id)
                        }
                    }
                }

                UiEvent.NavigateBack -> {
                    // TODO
                }

                is UiEvent.ShowSnackbar -> {
                    // TODO
                }

            }
        }
    }

    ListContent(
        todoList = todos,
        onEvent = viewModel::onEvent,

    )
}

// separar o conteudo do "schema" da tela
@Composable
fun ListContent(

    todoList: List<Todo>,
    onEvent: (ListEvent) -> Unit

) {
    Scaffold (

        floatingActionButton = {
            FloatingActionButton(onClick = { onEvent(ListEvent.AddEdit(null))}) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }

    )
    {   paddingValues ->
        LazyColumn (
            modifier = Modifier
                .consumeWindowInsets(paddingValues),
            contentPadding = PaddingValues(16.dp)
        ){
            // como se fosse um for
            itemsIndexed(todoList){ index, todo ->
                TodoItem(
                    todo = todo,
                    onCompletedChange = {
                        onEvent(ListEvent.CompleteChanged(todo.id, it))
                    },
                    onItemClick = {
                        onEvent(ListEvent.AddEdit(todo.id))
                    },
                    onDeleteClick = {
                        onEvent(ListEvent.Delete(todo.id))
                    }
                )

                if(index < todoList.lastIndex){
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}


@Preview
@Composable
private fun ListContentPreview() {
    TodoListTheme {
        ListContent(
            todoList = listOf(todo1, todo2, todo3),
            onEvent = {}
        )
    }
}