package com.example

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        get("/todos") {
            call.respond(todos)
        }

        get("/todos/{id}"){
            val id = call.parameters["id"]?.toIntOrNull()
            val todo = todos.find{it.id == id}
            if (todo != null) {
                call.respond(todo)
            }else{
                call.respond(HttpStatusCode.NotFound, "Not Found")
            }
        }

        post("/todos") {
            try {
                val request = call.receive<ToDoItem>()
                val newTodo = request.copy(id = nextId++)
                todos.add(newTodo)
                call.respond(HttpStatusCode.Created, newTodo)
            } catch (e: ContentTransformationException) {
                call.respond(HttpStatusCode.BadRequest, "Invalid JSON: ${e.message}")
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, "Error: ${e.message}")
            }
        }
        put("/todos/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
            val index = todos.indexOfFirst { it.id == id }
            if (index == -1) {
                call.respond(HttpStatusCode.NotFound)
            } else {
                val updated = call.receive<ToDoItem>().copy(id = id!!)
                todos[index] = updated
                call.respond(updated)
            }
        }

        delete("/todos/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
            val removed = todos.removeIf { it.id == id }
            if (removed) {
                call.respond(HttpStatusCode.NoContent)
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }
    }
}
