package id.jurnalku.app.service

import id.jurnalku.app.dto.UserResponse
import id.jurnalku.app.entity.User
import id.jurnalku.app.repository.UserRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository
) {
        fun login(nis: String, password: String): User? {
            val user = userRepository.findByNis(nis) ?: return null
            return if (user.password == password) user else null
        }

        fun getAllUser(page: Int, size: Int): Page<UserResponse> {
            val pageable: Pageable = PageRequest.of(page, size)
            val userPage = userRepository.findAll(pageable)

            return userPage.map { mapToResponse(it) }
        }

        fun getUserByNis(nis: String): UserResponse? {
            val user = userRepository.findByNis(nis) ?: return null
            return mapToResponse(user)
        }

        fun mapToResponse(user: User): UserResponse {
            val baseUrl = "http://localhost:8080/photos/"

            return UserResponse(
                nis = user.nis,
                name = user.name,
                grade = user.grade.name,
                rombel = user.rombel,
                photoUrl = user.photoProfile?.let { baseUrl + it }
            )
        }
    }