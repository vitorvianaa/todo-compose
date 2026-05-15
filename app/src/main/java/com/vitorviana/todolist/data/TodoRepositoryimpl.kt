package com.vitorviana.todolist.data

import com.vitorviana.todolist.domain.Todo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TodoRepositoryimpl(
    private val dao: TodoDao
): TodoRepository {

    override suspend fun insert(title: String, description: String?, id: Long?) {
        val entity = id?.let{
            dao.getById(it)?.copy(
                title = title,
                description = description
            )
        } ?: TodoEntity(
            title = title,
            description = description,
            isCompleted = false
        )

        dao.insert(entity)
    }

    override suspend fun updateCompleted(id: Long, isCompleted: Boolean) {
        val existentEntity = dao.getById(id) ?: return
        val updateEntity = existentEntity.copy(isCompleted = isCompleted)
        dao.insert(updateEntity)

    }

    override suspend fun delete(id: Long) {
        val existentEntity = dao.getById(id) ?: return
        dao.delete(existentEntity)
    }

    override fun getAll(): Flow<List<Todo>> {
        return dao.getAll().map{ entities ->
            entities.map { entity ->
                Todo(
                    id = entity.id,
                    title = entity.title,
                    description = entity.description,
                    isCompleted = entity.isCompleted
                )
            }
        }
    }

    override suspend fun getById(id: Long): Todo? {
        return dao.getById(id)?.let{ entity ->
            Todo(
                id = entity.id,
                title = entity.title,
                description = entity.description,
                isCompleted = entity.isCompleted
            )
        }
    }
}