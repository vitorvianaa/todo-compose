package com.vitorviana.todolist.domain


// minha model
data class Todo(
    val id: Long,
    val title: String,
    val description: String?,
    val isCompleted: Boolean,
)


// mocks
val todo1 = Todo(
    id = 1,
    title = "Todo 1",
    description = "Descricao para o todo 1",
    isCompleted = false
)

val todo2 = Todo(
    id = 2,
    title = "Todo 2",
    description = "Descricao para o todo 2",
    isCompleted = false
)

val todo3 = Todo(
    id = 3,
    title = "Todo 3",
    description = "Descricao para o todo 3",
    isCompleted = true
)