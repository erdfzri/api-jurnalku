package id.jurnalku.app.controller

import id.jurnalku.app.dto.LoginRequest
import id.jurnalku.app.service.UserService
import org.springframework.data.domain.Page
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/user")
class UserController(
    private val userService: UserService
) {

    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest): ResponseEntity<Any> {
        val user = userService.login(request.nis, request.password)

        return if (user != null) {
            ResponseEntity.ok(
                mapOf(
                    "code" to "00",
                    "status" to "success",
                    "user" to user
                )
            )
        } else {
            ResponseEntity.status(401).body(
                mapOf(
                    "code" to "401",
                    "status" to "unAuthorized",
                    "message" to "NIS atau password salah"
                )
            )
        }
    }

    // ======================================
    //        GET ALL USER WITH PAGINATION
    // ======================================
    @GetMapping("/all")
    fun getAllUsers(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "10") size: Int
    ): ResponseEntity<Any> {

        val usersPage = userService.getAllUser(page, size)

        return ResponseEntity.ok(
            mapOf(
                "code" to "00",
                "status" to "success",
                "data" to usersPage.content
            )
        )
    }

    @GetMapping("/{nis}")
    fun getUserByNis(@PathVariable nis: String): ResponseEntity<Any> {

        val user = userService.getUserByNis(nis)

        return if (user != null) {
            ResponseEntity.ok(
                mapOf(
                    "code" to "00",
                    "status" to "success",
                    "data" to user
                )
            )
        } else {
            ResponseEntity.status(404).body(
                mapOf(
                    "code" to "404",
                    "status" to "not_found",
                    "message" to "User dengan NIS $nis tidak ditemukan"
                )
            )
        }
    }

}
